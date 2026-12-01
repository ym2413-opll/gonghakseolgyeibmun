// src/components/common/ProfessorCustomCourseAdder.jsx
import React, { useMemo, useState } from 'react';
import { Plus, Trash2 } from 'lucide-react';
import {
  formatSemesterLabel,
  getAllowedSignupSemesters,
  normalizeSemester
} from '../../utils/semester';

export function buildCustomDraftPickerCourses(customCourses = [], professorName = '본인', defaultDepartment = '') {
  return (customCourses || []).map((cc) => ({
    id: cc.id,
    name: cc.name,
    code: cc.code || '',
    semester: cc.semester,
    department: cc.department || defaultDepartment || '',
    college: '',
    completionType: cc.completionType || '전공선택',
    isCustomDraft: true,
    professors: [
      {
        id: 'self-draft',
        name: professorName || '본인',
        section: cc.section || '미정',
        department: cc.department || defaultDepartment || '',
        isRegistered: true
      }
    ]
  }));
}

const ProfessorCustomCourseAdder = ({
  customCourses = [],
  onChangeCustomCourses,
  currentSemester = '2026-2',
  defaultDepartment = '',
  onError = null,
  datalistId = 'prof-custom-section-options'
}) => {
  const semesterOptions = useMemo(
    () => getAllowedSignupSemesters(currentSemester || '2026-2'),
    [currentSemester]
  );

  const [showBox, setShowBox] = useState(false);
  const [draftName, setDraftName] = useState('');
  const [draftCode, setDraftCode] = useState('');
  const [draftSemester, setDraftSemester] = useState(currentSemester || '2026-2');
  const [draftSection, setDraftSection] = useState('');
  const [draftCompType, setDraftCompType] = useState('전공선택');

  const handleAdd = () => {
    if (onError) onError('');
    if (customCourses.length >= 10) {
      if (onError) onError('직접 추가할 수 있는 강의는 최대 10개까지입니다.');
      return;
    }
    const cleanName = draftName.trim().slice(0, 100);
    if (!cleanName) {
      if (onError) onError('직접 추가할 담당 강의의 과목명을 입력해 주세요.');
      return;
    }
    const cleanCode = draftCode.trim().slice(0, 40);
    if (!cleanCode) {
      if (onError) onError('직접 추가할 담당 강의의 학수번호를 입력해 주세요.');
      return;
    }
    const rawSem = normalizeSemester(draftSemester || currentSemester || '2026-2');
    const cleanSem = semesterOptions.includes(rawSem) ? rawSem : semesterOptions[0];
    const cleanSec = (draftSection.trim() || '미정').slice(0, 20);
    onChangeCustomCourses([
      ...customCourses,
      {
        id: `custom-${Date.now()}-${Math.random().toString(36).slice(2, 6)}`,
        name: cleanName,
        code: cleanCode,
        semester: cleanSem,
        section: cleanSec,
        department: defaultDepartment || '',
        completionType: draftCompType || '전공선택'
      }
    ]);
    setDraftName('');
    setDraftCode('');
    setDraftSection('');
  };

  const handleRemove = (tempId) => {
    onChangeCustomCourses(customCourses.filter((item) => item.id !== tempId));
  };

  return (
    <div className="prof-signup-custom-course-wrap">
      <div className="prof-signup-custom-header">
        <span className="text-xs text-muted">
          목록에 담당 강의가 없다면 직접 추가할 수 있습니다.
        </span>
        <button
          type="button"
          className="btn btn-outline btn-xs"
          onClick={() => setShowBox((prev) => !prev)}
        >
          <Plus size={13} />
          <span>{showBox ? '접기' : '직접 추가'}</span>
        </button>
      </div>

      {showBox && (
        <div className="prof-signup-custom-form">
          <div className="auth-form-grid-2">
            <div className="form-group" style={{ marginBottom: 8 }}>
              <label className="form-label">과목명 *</label>
              <input
                type="text"
                className="form-input"
                placeholder="예: 캡스톤설계"
                value={draftName}
                onChange={(e) => setDraftName(e.target.value)}
              />
            </div>
            <div className="form-group" style={{ marginBottom: 8 }}>
              <label className="form-label">학수번호 *</label>
              <input
                type="text"
                className="form-input"
                placeholder="예: 7000-1-2957"
                value={draftCode}
                onChange={(e) => setDraftCode(e.target.value)}
                maxLength={40}
              />
            </div>
          </div>

          <div className="auth-form-grid-2">
            <div className="form-group" style={{ marginBottom: 8 }}>
              <label className="form-label">개설 학기</label>
              <select
                className="form-select"
                value={semesterOptions.includes(draftSemester) ? draftSemester : semesterOptions[0]}
                onChange={(e) => setDraftSemester(e.target.value)}
              >
                {semesterOptions.map((sem) => (
                  <option key={sem} value={sem}>
                    {formatSemesterLabel(sem)} ({sem})
                  </option>
                ))}
              </select>
            </div>
            <div className="form-group" style={{ marginBottom: 8 }}>
              <label className="form-label">이수구분</label>
              <select
                className="form-select"
                value={draftCompType}
                onChange={(e) => setDraftCompType(e.target.value)}
              >
                <option value="전공선택">전공선택</option>
                <option value="전공필수">전공필수</option>
                <option value="교양선택">교양선택</option>
                <option value="교양필수">교양필수</option>
                <option value="기초필수">기초필수</option>
              </select>
            </div>
          </div>

          <div className="form-group" style={{ marginBottom: 10 }}>
            <label className="form-label">분반 (선택)</label>
            <div style={{ display: 'flex', gap: 6 }}>
              <input
                type="text"
                list={datalistId}
                className="form-input"
                style={{ flex: 1 }}
                placeholder="미입력 시 미정 (예: 전체, 01)"
                value={draftSection}
                onChange={(e) => setDraftSection(e.target.value)}
                maxLength={20}
              />
              <datalist id={datalistId}>
                <option value="전체" />
                <option value="미정" />
                <option value="01분반" />
                <option value="02분반" />
                <option value="03분반" />
              </datalist>
              <button
                type="button"
                className={`btn btn-xs ${draftSection.trim() === '전체' ? 'btn-primary' : 'btn-outline'}`}
                style={{ height: 38, whiteSpace: 'nowrap' }}
                onClick={() =>
                  setDraftSection((prev) => (prev.trim() === '전체' ? '' : '전체'))
                }
              >
                전체
              </button>
            </div>
          </div>

          <div style={{ display: 'flex', justifyContent: 'flex-end' }}>
            <button
              type="button"
              className="btn btn-secondary btn-sm"
              style={{ width: '100%', justifyContent: 'center' }}
              onClick={handleAdd}
            >
              <Plus size={14} /> 강의 추가
            </button>
          </div>
        </div>
      )}

      {customCourses.length > 0 && (
        <div className="prof-signup-custom-list">
          {customCourses.map((cc) => (
            <span key={cc.id} className="prof-signup-custom-chip">
              <strong>{cc.name}</strong>
              {cc.code ? ` (${cc.code})` : ''} · {cc.section} · {formatSemesterLabel(cc.semester)}
              <button
                type="button"
                className="chip-remove-btn"
                onClick={() => handleRemove(cc.id)}
                aria-label="삭제"
              >
                <Trash2 size={12} />
              </button>
            </span>
          ))}
        </div>
      )}
    </div>
  );
};

export default ProfessorCustomCourseAdder;
