package com.gonghak.dto

import com.gonghak.models.QuestionCategory
import com.gonghak.models.QuestionStatus
import com.gonghak.models.UserRole
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null
)

@Serializable
data class ErrorResponse(
    val success: Boolean = false,
    val message: String
)

@Serializable
data class UserDto(
    val id: String,
    val name: String,
    val role: UserRole,
    val identifier: String,
    val department: String,
    val displayTag: String,
    val nickname: String? = null,
    val isDemo: Boolean = false,
    val username: String? = null,
    val email: String? = null,
    val isAdmin: Boolean = false,
    val isWithdrawn: Boolean = false,
    val questionBanUntil: String? = null,
    val answerBanUntil: String? = null,
    val courses: List<CourseDto> = emptyList()
)

@Serializable
data class UpdateAdminNicknameRequest(
    val nickname: String? = null
)

@Serializable
data class CourseSelectionItemDto(
    val courseId: String,
    val courseProfessorId: String? = null
)

@Serializable
data class ProfessorSignupCourseInput(
    val name: String,
    val code: String = "",
    val semester: String = "",
    val section: String = "01분반",
    val college: String = "",
    val department: String = "",
    val completionType: String = "전선",
    val credit: Int = 3,
    val schedule: String = ""
)

@Serializable
data class RegisterRequest(
    val role: UserRole = UserRole.STUDENT,
    val username: String = "",
    val password: String,
    val name: String? = null,
    val department: String,
    val identifier: String? = null, // 학생 학번 또는 교번
    val entryYear: Int? = null,
    val isForeign: Boolean = false,
    val email: String? = null,      // 교수 이메일
    val professorInviteCode: String? = null,
    val courseIds: List<String> = emptyList(),
    val courseNames: List<String> = emptyList(),
    val courseSelections: List<CourseSelectionItemDto> = emptyList(),
    val newCourses: List<ProfessorSignupCourseInput> = emptyList()
)

@Serializable
data class RegistrationPolicyDto(
    val professorInviteRequired: Boolean = false
)

@Serializable
data class DemoLoginRequest(
    val userId: String
)

@Serializable
data class NextStudentIdResponse(
    val studentId: String,
    val year: Int,
    val serial: String,
    val isForeign: Boolean = false
)

@Serializable
data class LoginRequest(
    val username: String,
    val password: String
)

@Serializable
data class AuthResponse(
    val token: String,
    val user: UserDto
)

@Serializable
data class UserSettingDto(
    val userId: String,
    val themeMode: String, // light, dark, green, system
    val fontSize: String,  // sm, md, lg, xl
    val helpLevel: String = "SOME", // NONE, SOME, ALL
    val exhibitionMode: Boolean = false
)

@Serializable
data class UpdateUserSettingRequest(
    val themeMode: String? = null,
    val fontSize: String? = null,
    val helpLevel: String? = null,
    val exhibitionMode: Boolean? = null
)

@Serializable
data class ProfessorNotificationSettingDto(
    val professorId: String,
    val quietHoursEnabled: Boolean,
    val quietHoursStart: String,
    val quietHoursEnd: String,
    val notifyOtherProfessorQuestions: Boolean,
    val emailEnabled: Boolean = true,
    val notificationScope: String = "ALL_SECTIONS", // NONE, ASSIGNED_SECTION, ALL_SECTIONS
    val emailScope: String = "ASSIGNED_SECTION",    // NONE, ASSIGNED_SECTION, ALL_SECTIONS
    val notificationEmail: String? = null
)

@Serializable
data class UpdateProfessorNotificationSettingRequest(
    val quietHoursEnabled: Boolean? = null,
    val quietHoursStart: String? = null,
    val quietHoursEnd: String? = null,
    val notifyOtherProfessorQuestions: Boolean? = null,
    val emailEnabled: Boolean? = null,
    val notificationScope: String? = null,
    val emailScope: String? = null,
    val notificationEmail: String? = null
)

@Serializable
data class UnifiedSettingDto(
    val userId: String? = null,
    val theme: String = "light",
    val themeMode: String = "light",
    val fontSize: String = "md",
    val helpLevel: String = "SOME",
    val dndEnabled: Boolean = false,
    val dndStartTime: String = "22:00",
    val dndEndTime: String = "08:00",
    val coProfNotification: Boolean = true,
    val emailEnabled: Boolean = true,
    val notificationScope: String = "ALL_SECTIONS",
    val emailScope: String = "ASSIGNED_SECTION",
    val notificationEmail: String? = null,
    val activeCategories: Map<String, Boolean> = mapOf("grade" to true, "assignment" to true, "lecture" to true),
    val exhibitionMode: Boolean = false
)

@Serializable
data class UpdateUnifiedSettingRequest(
    val userId: String? = null,
    val theme: String? = null,
    val themeMode: String? = null,
    val fontSize: String? = null,
    val helpLevel: String? = null,
    val dndEnabled: Boolean? = null,
    val dndStartTime: String? = null,
    val dndEndTime: String? = null,
    val coProfNotification: Boolean? = null,
    val emailEnabled: Boolean? = null,
    val notificationScope: String? = null,
    val emailScope: String? = null,
    val notificationEmail: String? = null,
    val activeCategories: Map<String, Boolean>? = null,
    val exhibitionMode: Boolean? = null
)

@Serializable
data class CategorySettingDto(
    val category: QuestionCategory,
    val isEnabled: Boolean
)

@Serializable
data class UpdateCategorySettingRequest(
    val category: QuestionCategory,
    val isEnabled: Boolean
)

@Serializable
data class ProfessorSimpleDto(
    val id: String,
    val name: String,
    val department: String,
    val section: String,
    val schedule: String = "",
    val isRegistered: Boolean = true,
    val courseProfessorId: String? = null
)

@Serializable
data class CourseDto(
    val id: String,
    val name: String,
    val code: String,
    val semester: String,
    val college: String = "",
    val department: String = "",
    val major: String = "",
    val completionType: String = "",
    val credit: Int = 3,
    val professors: List<ProfessorSimpleDto> = emptyList(),
    val availableCategories: List<QuestionCategory> = emptyList(),
    val assignedProfessorId: String? = null,
    val assignedProfessorName: String? = null,
    val assignedProfessorRegistered: Boolean = true,
    val assignedCourseProfessorId: String? = null,
    val assignedSection: String? = null,
    val myCourseProfessorIds: List<String> = emptyList(),
    val mySections: List<String> = emptyList(),
    val prevCourseId: String? = null,
    val prevCourseName: String? = null,
    val prevCourseSemester: String? = null,
    val nextCourseId: String? = null,
    val nextCourseName: String? = null,
    val nextCourseSemester: String? = null,
    val aliases: List<String> = emptyList()
)

@Serializable
data class DepartmentDto(
    val id: String,
    val name: String,
    val college: String = "",
    val aliases: List<String> = emptyList(),
    val createdAt: String = ""
)

@Serializable
data class CreateDepartmentRequest(
    val name: String,
    val college: String = "",
    val aliases: List<String> = emptyList()
)

@Serializable
data class UpdateDepartmentRequest(
    val name: String? = null,
    val college: String? = null,
    val aliases: List<String>? = null,
    val keepOldNameAsAlias: Boolean = true
)

@Serializable
data class DepartmentAliasRequest(
    val alias: String
)

@Serializable
data class RenameAliasRequest(
    val oldAlias: String,
    val newAlias: String
)

@Serializable
data class CollegeDto(
    val id: String,
    val name: String,
    val aliases: List<String> = emptyList(),
    val createdAt: String = ""
)

@Serializable
data class CreateCollegeRequest(
    val name: String,
    val aliases: List<String> = emptyList()
)

@Serializable
data class UpdateCollegeRequest(
    val name: String? = null,
    val aliases: List<String>? = null,
    val keepOldNameAsAlias: Boolean = true
)

@Serializable
data class CreateCourseRequest(
    val name: String,
    val code: String = "",
    val semester: String = "2026-2",
    val scopeType: String? = null, // "DEPARTMENT" | "COLLEGE" | "ALL"
    val college: String = "",
    val department: String = "",
    val major: String = "",
    val completionType: String = "전선",
    val credit: Int = 3,
    val professorId: String? = null,
    val section: String = "01분반",
    val schedule: String = "",
    val prevCourseId: String? = null,
    val autoLinkPrevSemester: Boolean = true
)

@Serializable
data class UpdateCourseRequest(
    val name: String? = null,
    val code: String? = null,
    val semester: String? = null,
    val scopeType: String? = null, // "DEPARTMENT" | "COLLEGE" | "ALL"
    val college: String? = null,
    val department: String? = null,
    val major: String? = null,
    val completionType: String? = null,
    val credit: Int? = null,
    val prevCourseId: String? = null,
    val unlinkPrevCourse: Boolean = false,
    val keepOldNameAsAlias: Boolean = false,
    val aliases: List<String>? = null
)

@Serializable
data class LinkCourseRequest(
    val prevCourseId: String? = null
)

@Serializable
data class SemesterRolloverRequest(
    val targetSemester: String,
    val autoLinkSameNameCourses: Boolean = true
)

@Serializable
data class SemesterRolloverResultDto(
    val previousSemester: String,
    val currentSemester: String,
    val autoLinkedCount: Int,
    val availableSemesters: List<String>
)

@Serializable
data class ExcelCourseImportResultDto(
    val semester: String,
    val createdCourses: Int,
    val updatedCourses: Int,
    val createdSections: Int,
    val autoLinkedCourses: Int,
    val totalRowsRead: Int
)

@Serializable
data class AdminTrashItemDto(
    val id: String,
    val entityType: String, // COURSE, QUESTION, ANSWER
    val entityId: String,
    val title: String,
    val summary: String = "",
    val deletedBy: String? = null,
    val deletedAt: String,
    val expiresAt: String,
    val remainingDays: Long = 30
)

@Serializable
data class AdminBatchOperationDto(
    val type: String,
    val targetId: String? = null,
    val label: String = "",
    val payload: kotlinx.serialization.json.JsonObject = kotlinx.serialization.json.JsonObject(emptyMap())
)

@Serializable
data class AdminBatchCommitRequest(
    val operations: List<AdminBatchOperationDto> = emptyList()
)

@Serializable
data class AdminBatchCommitResultDto(
    val committedCount: Int,
    val summary: List<String> = emptyList()
)

@Serializable
data class UpdateUserCoursesRequest(
    val courseIds: List<String> = emptyList(),
    val courseSelections: List<CourseSelectionItemDto> = emptyList(),
    val newCourses: List<ProfessorSignupCourseInput> = emptyList()
)

@Serializable
data class CourseListResponse(
    val total: Long,
    val page: Int,
    val pageSize: Int,
    val courses: List<CourseDto>
)

@Serializable
data class CourseSummaryDto(
    val title: String? = null,
    val semester: String,
    val currentSemester: String = semester,
    val availableSemesters: List<String> = emptyList(),
    val totalCourses: Long,
    val totalSections: Long,
    val totalProfessors: Long,
    val colleges: List<String> = emptyList(),
    val departments: List<String> = emptyList()
)

@Serializable
data class CourseDataFile(
    val metadata: CourseDataMetadata,
    val professors: List<ImportedProfessorDto>,
    val courses: List<ImportedCourseDto>
)

@Serializable
data class CourseDataMetadata(
    val title: String? = null,
    val semester: String,
    val generatedAt: String,
    val totalCourses: Int,
    val totalSections: Int,
    val totalProfessors: Int
)

@Serializable
data class ImportedProfessorDto(
    val id: String,
    val name: String,
    val department: String,
    val identifier: String
)

@Serializable
data class ImportedSectionDto(
    val section: String,
    val sectionCode: String = "",
    val fullCode: String = "",
    val professorName: String,
    val professorId: String? = null,
    val schedule: String = "",
    val capacity: Int = 0,
    val remark: String = ""
)

@Serializable
data class ImportedCourseDto(
    val id: String,
    val name: String,
    val code: String,
    val semester: String,
    val college: String = "",
    val department: String = "",
    val major: String = "",
    val generalEduType: String = "",
    val completionType: String = "",
    val credit: Int = 3,
    val hours: Int = 3,
    val sections: List<ImportedSectionDto> = emptyList()
)

@Serializable
data class RefineQuestionRequest(
    val rawContent: String? = null,
    val text: String? = null,
    val title: String? = null,
    val rawTitle: String? = null,
    val courseName: String? = null,
    val professorName: String? = null,
    val studentName: String? = null,
    val studentDepartment: String? = null,
    val studentIdentifier: String? = null,
    val category: QuestionCategory? = null,
    val studentInfo: Map<String, String>? = null,
    val isFollowUp: Boolean = false,
    val isAnonymous: Boolean = false,
    val previousAnswer: String? = null
) {
    val effectiveContent: String
        get() = text?.takeIf { it.isNotBlank() } ?: rawContent ?: ""

    val effectiveTitle: String?
        get() = title?.takeIf { it.isNotBlank() } ?: rawTitle?.takeIf { it.isNotBlank() }

    val effectiveProfessorName: String?
        get() = professorName?.takeIf { it.isNotBlank() }

    val effectiveStudentName: String?
        get() = studentName?.takeIf { it.isNotBlank() }
            ?: studentInfo?.get("name")?.takeIf { it.isNotBlank() }

    val effectiveStudentDepartment: String?
        get() = studentDepartment?.takeIf { it.isNotBlank() }
            ?: studentInfo?.get("department")?.takeIf { it.isNotBlank() }

    val effectiveStudentIdentifier: String?
        get() = studentIdentifier?.takeIf { it.isNotBlank() }
            ?: studentInfo?.get("studentId")?.takeIf { it.isNotBlank() }
            ?: studentInfo?.get("identifier")?.takeIf { it.isNotBlank() }
}

@Serializable
data class DirectiveHighlightDto(
    val index: Int = 0,
    val directive: String = "",
    val replacement: String = "",
    val start: Int = -1,
    val end: Int = -1
)

@Serializable
data class RefineQuestionResponse(
    val original: String = "",
    val refined: String = "",
    val rawContent: String = original,
    val refinedContent: String = refined,
    val originalTitle: String? = null,
    val refinedTitle: String? = null,
    val politenessScore: Int = 98,
    val changes: List<String> = listOf("원문 문장을 직접 인용하지 않고 정중한 학술 문장으로 전면 재구성", "질문 제목을 명확하고 품격 있는 학업 문의 양식으로 윤색", "경어체 및 대학 질의응답 표준 예절 적용"),
    val directiveHighlights: List<DirectiveHighlightDto> = emptyList()
)

@Serializable
data class GenerateFormulaRequest(
    val instruction: String = "",
    val displayMode: String = "inline"
)

@Serializable
data class GenerateFormulaResponse(
    val instruction: String = "",
    val latex: String = "",
    val wrapped: String = "",
    val displayMode: String = "inline",
    val usedAi: Boolean = false
)

@Serializable
data class CreateQuestionRequest(
    val courseId: String = "",
    val courseName: String? = null,
    val courseGroup: String? = null,
    val courseProfessorId: String? = null,
    val profId: String? = null,
    val profName: String? = null,
    val category: QuestionCategory = QuestionCategory.LECTURE,
    val title: String? = null,
    val rawContent: String? = null,
    val content: String? = null,
    val refinedContent: String? = null,
    val originalContent: String? = null,
    val hasAiRefined: Boolean? = false,
    val studentId: String? = null,
    val studentName: String? = null,
    val studentTag: String? = null,
    val department: String? = null,
    val isAnonymous: Boolean = false,
    val attachmentIds: List<String> = emptyList(),
    val attachments: List<AttachmentDto> = emptyList()
) {
    val effectiveRawContent: String
        get() = originalContent?.takeIf { it.isNotBlank() }
            ?: rawContent?.takeIf { it.isNotBlank() }
            ?: content
            ?: ""

    val effectiveRefinedContent: String?
        get() = refinedContent ?: content
}

@Serializable
data class UpdateQuestionRequest(
    val title: String? = null,
    val content: String? = null,
    val rawContent: String? = null,
    val refinedContent: String? = null,
    val originalContent: String? = null,
    val category: QuestionCategory? = null,
    val isAnonymous: Boolean? = null,
    val hasAiRefined: Boolean? = null
)

@Serializable
data class AnswerDto(
    val id: String,
    val questionId: String,
    val professorId: String,
    val professorName: String,
    val professorDepartment: String,
    val content: String,
    val originalContent: String = "",
    val isAssignedProfessor: Boolean,
    val createdAt: String,
    val authorId: String = professorId,
    val authorName: String = professorName,
    val authorRole: String = "PROFESSOR",
    val authorTitle: String = if (authorRole == "STUDENT") "질문자 추가 질문" else if (isAssignedProfessor) "담당교수" else "같은 과목 교수 (공동 답변)",
    val isPrimaryProf: Boolean = isAssignedProfessor,
    val isHidden: Boolean = false,
    val sequenceNumber: Int = 2,
    val isAdminAuthor: Boolean = false,
    val canModerate: Boolean = false,
    val attachmentCount: Int = 0,
    val attachments: List<AttachmentDto> = emptyList()
)

@Serializable
data class QuestionListItemDto(
    val id: String,
    val courseId: String,
    val courseName: String,
    val category: QuestionCategory,
    val title: String? = null,
    val authorDisplayName: String,
    val isAnonymous: Boolean,
    val isMyQuestion: Boolean,
    val status: QuestionStatus,
    val hasAnswers: Boolean,
    val isAnsweredByAssignedProfessor: Boolean,
    val createdAt: String,
    val profId: String? = null,
    val profName: String? = null,
    val content: String = "",
    val originalContent: String = "",
    val studentId: String? = null,
    val studentTag: String? = null,
    val studentName: String? = null,
    val realStudentId: String? = null,
    val realStudentName: String? = null,
    val realStudentTag: String? = null,
    val realStudentIdentifier: String? = null,
    val isHidden: Boolean = false,
    val isThreadOpen: Boolean = false,
    val lastSequenceNumber: Int = 1,
    val isAdminAuthor: Boolean = false,
    val isDeleted: Boolean = false,
    val deletedAt: String? = null,
    val canDelete: Boolean = false,
    val answers: List<AnswerDto> = emptyList(),
    val attachmentCount: Int = 0,
    val attachments: List<AttachmentDto> = emptyList(),
    val courseProfessorId: String? = null,
    val section: String? = null,
    val semester: String = "",
    val currentSemester: String = "",
    val isPastSemester: Boolean = false
)

@Serializable
data class QuestionDetailDto(
    val id: String,
    val courseId: String,
    val courseName: String,
    val category: QuestionCategory,
    val title: String? = null,
    val rawContent: String,
    val refinedContent: String,
    val authorDisplayName: String,
    val isAnonymous: Boolean,
    val isMyQuestion: Boolean,
    val assignedProfessorId: String,
    val assignedProfessorName: String,
    val isAnsweredByAssignedProfessor: Boolean,
    val canAnswer: Boolean,
    val canFollowUp: Boolean = false,
    val status: QuestionStatus = QuestionStatus.OPEN,
    val answers: List<AnswerDto>,
    val createdAt: String,
    val profId: String = assignedProfessorId,
    val profName: String = assignedProfessorName,
    val content: String = refinedContent.ifBlank { rawContent },
    val originalContent: String = rawContent,
    val studentId: String? = null,
    val studentTag: String? = null,
    val studentName: String? = null,
    val realStudentId: String? = null,
    val realStudentName: String? = null,
    val realStudentTag: String? = null,
    val realStudentIdentifier: String? = null,
    val isHidden: Boolean = false,
    val isThreadOpen: Boolean = false,
    val lastSequenceNumber: Int = 1,
    val isAdminAuthor: Boolean = false,
    val isDeleted: Boolean = false,
    val deletedAt: String? = null,
    val canDelete: Boolean = false,
    val attachments: List<AttachmentDto> = emptyList(),
    val courseProfessorId: String? = null,
    val section: String? = null,
    val semester: String = "",
    val currentSemester: String = "",
    val isPastSemester: Boolean = false
)

@Serializable
data class ToggleThreadOpenRequest(
    val isThreadOpen: Boolean
)

@Serializable
data class CreateAnswerRequest(
    val content: String,
    val authorId: String? = null,
    val authorName: String? = null,
    val authorTitle: String? = null,
    val isPrimaryProf: Boolean? = null,
    val attachmentIds: List<String> = emptyList()
)

@Serializable
data class CreateFollowUpRequest(
    val content: String,
    val originalContent: String? = null,
    val hasAiRefined: Boolean = false,
    val attachmentIds: List<String> = emptyList()
)

@Serializable
data class SimilarQuestionDto(
    val id: String,
    val title: String? = null,
    val snippet: String,
    val category: QuestionCategory,
    val similarity: Double,
    val answerCount: Int,
    val topAnswerSnippet: String? = null,
    val content: String = snippet,
    val similarityScore: Int = (similarity * 100).toInt(),
    val answers: List<AnswerDto> = emptyList(),
    val attachmentCount: Int = 0,
    val attachments: List<AttachmentDto> = emptyList(),
    val courseName: String? = null,
    val section: String? = null,
    val semester: String = "",
    val currentSemester: String = "",
    val isPastSemester: Boolean = false
)

@Serializable
data class SimilarQuestionRequest(
    val query: String? = null,
    val text: String? = null,
    val category: QuestionCategory = QuestionCategory.LECTURE,
    val courseId: String? = null,
    val excludeId: String? = null
) {
    val effectiveQuery: String
        get() = text?.takeIf { it.isNotBlank() } ?: query ?: ""
}

@Serializable
data class NotificationDto(
    val id: String,
    val type: String,
    val title: String? = null,
    val message: String,
    val referenceId: String?,
    val isRead: Boolean,
    val isHeld: Boolean,
    val releaseAt: String?,
    val createdAt: String,
    val userId: String? = null,
    val questionId: String? = referenceId
)

@Serializable
data class VapidPublicKeyDto(
    val publicKey: String,
    val enabled: Boolean = true
)

@Serializable
data class PushSubscriptionKeysDto(
    val p256dh: String,
    val auth: String
)

@Serializable
data class SubscribePushRequest(
    val endpoint: String,
    val keys: PushSubscriptionKeysDto
)

@Serializable
data class UnsubscribePushRequest(
    val endpoint: String
)

@Serializable
data class AttachmentDto(
    val id: String,
    val questionId: String? = null,
    val answerId: String? = null,
    val originalName: String,
    val savedName: String = "",
    val fileSize: Long,
    val originalSize: Long = fileSize,
    val mimeType: String,
    val isImage: Boolean = false,
    val isCompressed: Boolean = false,
    val compressionRatio: Double = 0.0,
    val url: String = "",
    val downloadUrl: String = "",
    val createdAt: String = ""
)

@Serializable
data class FileUploadResponse(
    val success: Boolean = true,
    val attachment: AttachmentDto,
    val message: String? = null
)

@Serializable
data class ToggleHideRequest(
    val isHidden: Boolean
)

@Serializable
data class UserSanctionRequest(
    val action: String, // WITHDRAW, RESTORE, BAN_QUESTION, UNBAN_QUESTION, BAN_ANSWER, UNBAN_ANSWER
    val durationDays: Int? = null,
    val durationHours: Int? = null,
    val until: String? = null
)

@Serializable
data class ConsoleAdminRequest(
    val username: String,
    val grant: Boolean = true
)

@Serializable
data class EmailLogDto(
    val id: String,
    val recipientEmail: String,
    val professorId: String? = null,
    val questionId: String? = null,
    val subject: String,
    val body: String,
    val status: String,
    val createdAt: String
)

@Serializable
data class InboundEmailWebhookRequest(
    val messageId: String? = null,
    val from: String,
    val to: String,
    val subject: String? = null,
    val textBody: String? = null,
    val htmlBody: String? = null,
    val spfResult: String? = null,
    val dkimResult: String? = null,
    val dmarcResult: String? = null,
    val authenticationResults: String? = null,
    val inReplyTo: String? = null
)

@Serializable
data class InboundEmailWebhookResponse(
    val accepted: Boolean,
    val alreadyProcessed: Boolean = false,
    val questionId: String? = null,
    val answerId: String? = null,
    val message: String
)
