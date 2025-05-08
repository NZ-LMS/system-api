package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestLessonAssignmentDTO;
import com.nozomi.system_api.dto.response.ResponseLessonAssignmentDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedLessonAssignmentDTO;
import com.nozomi.system_api.entity.enums.LessonAssignmentStatusTypes;

public interface LessonAssignmentService {
    String createAssignment(RequestLessonAssignmentDTO dto, String lessonId);
    void updateAssignment(RequestLessonAssignmentDTO dto, String assignmentId);
    void changeStatus(LessonAssignmentStatusTypes statusType, String assignmentId);
    void deleteAssignment(String assignmentId);
    ResponseLessonAssignmentDTO findById(String assignmentId);
    PaginatedLessonAssignmentDTO getAllByLessonId(String lessonId, int page, int size, Boolean areOnlyActivated);
}
