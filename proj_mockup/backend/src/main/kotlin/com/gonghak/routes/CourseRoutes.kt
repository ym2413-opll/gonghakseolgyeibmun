package com.gonghak.routes

import com.gonghak.dto.ApiResponse
import com.gonghak.dto.UpdateCategorySettingRequest
import com.gonghak.dto.UpdateUserCoursesRequest
import com.gonghak.service.UserService
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.UUID

fun Route.courseRoutes(userService: UserService) {
    val myCoursesUpdateLimiter = SlidingWindowRateLimiter(maxRequests = 20, windowMillis = 60_000L)
    val myCustomCourseCreateLimiter = SlidingWindowRateLimiter(maxRequests = 5, windowMillis = 60_000L)

    route("/api/departments") {
        get {
            val departments = userService.getDepartments()
            call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = departments))
        }
    }

    route("/api/colleges") {
        get {
            val colleges = userService.getColleges()
            call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = colleges))
        }
    }

    route("/api/courses") {
        get {
            val isAll = call.request.queryParameters["all"]?.toBoolean() ?: false
            val query = call.request.queryParameters["query"]?.take(100)
            val college = call.request.queryParameters["college"]?.take(100)
            val dept = call.request.queryParameters["department"]?.take(100)
            val semester = call.request.queryParameters["semester"]?.take(30)

            if (isAll || query != null || college != null || dept != null || semester != null) {
                val page = call.request.queryParameters["page"]?.toIntOrNull() ?: 1
                val defaultLimit = if (isAll) 5000 else 100
                val limit = (call.request.queryParameters["limit"]?.toIntOrNull() ?: defaultLimit).coerceIn(1, 5000)
                val result = userService.searchCourses(query, college, dept, semester, page, limit)
                call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = result))
            } else {
                val user = call.requireAuthenticatedUser(userService) ?: return@get
                val courses = userService.getCoursesForUser(UUID.fromString(user.id))
                call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = courses))
            }
        }

        put("/my") {
            val user = call.requireAuthenticatedUser(userService) ?: return@put
            val rateKey = "${user.id}|${call.clientRateLimitKey()}"
            if (!myCoursesUpdateLimiter.allow(rateKey)) {
                return@put call.respond(
                    HttpStatusCode.TooManyRequests,
                    ApiResponse<String>(success = false, message = "과목 설정 변경 요청이 너무 많습니다. 잠시 후 다시 시도해 주세요.")
                )
            }
            val request = call.receive<UpdateUserCoursesRequest>()
            if (request.newCourses.isNotEmpty() && !myCustomCourseCreateLimiter.allow(rateKey)) {
                return@put call.respond(
                    HttpStatusCode.TooManyRequests,
                    ApiResponse<String>(success = false, message = "강의 직접 추가 요청이 너무 많습니다. 잠시 후 다시 시도해 주세요.")
                )
            }
            try {
                val updated = userService.updateUserCourses(
                    UUID.fromString(user.id),
                    request.courseIds,
                    request.courseSelections,
                    request.newCourses
                )
                call.respond(
                    HttpStatusCode.OK,
                    ApiResponse(success = true, data = updated, message = "과목 설정이 저장되었습니다.")
                )
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, ApiResponse<String>(success = false, message = e.message))
            }
        }

        get("/summary") {
            val summary = userService.getCoursesSummary()
            call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = summary))
        }

        get("/search") {
            val query = call.request.queryParameters["query"]
            val college = call.request.queryParameters["college"]
            val dept = call.request.queryParameters["department"]
            val semester = call.request.queryParameters["semester"]
            val page = call.request.queryParameters["page"]?.toIntOrNull() ?: 1
            val limit = call.request.queryParameters["limit"]?.toIntOrNull() ?: 100
            val result = userService.searchCourses(query, college, dept, semester, page, limit)
            call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = result))
        }

        get("/{courseId}") {
            val courseIdParam = call.parameters["courseId"] ?: return@get call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(success = false, message = "강의 ID가 필요합니다.")
            )
            val courseId = parseCourseIdStrict(courseIdParam)
            val course = userService.getCourseById(courseId)
            if (course != null) {
                call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = course))
            } else {
                call.respond(HttpStatusCode.NotFound, ApiResponse<Unit>(success = false, message = "강의를 찾을 수 없습니다."))
            }
        }

        get("/{courseId}/categories") {
            val prof = call.requireProfessorOrAdmin(userService) ?: return@get
            val profId = UUID.fromString(prof.id)
            val courseIdParam = call.parameters["courseId"] ?: return@get call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(success = false, message = "강의 ID가 필요합니다.")
            )
            val courseId = parseCourseIdStrict(courseIdParam)
            val categories = userService.getProfessorCategories(profId, courseId)
            call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = categories))
        }

        put("/{courseId}/categories") {
            val prof = call.requireProfessorOrAdmin(userService) ?: return@put
            val profId = UUID.fromString(prof.id)
            val courseIdParam = call.parameters["courseId"] ?: return@put call.respond(
                HttpStatusCode.BadRequest,
                ApiResponse<Unit>(success = false, message = "강의 ID가 필요합니다.")
            )
            val courseId = parseCourseIdStrict(courseIdParam)
            val request = call.receive<UpdateCategorySettingRequest>()
            val updated = userService.updateCategorySetting(profId, courseId, request)
            call.respond(HttpStatusCode.OK, ApiResponse(success = true, data = updated))
        }
    }
}
