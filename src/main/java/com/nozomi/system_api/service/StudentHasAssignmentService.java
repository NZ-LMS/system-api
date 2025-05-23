package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestStudentHasAssignmentDTO;
import com.nozomi.system_api.dto.request.RequestStudentHasAssignmentUpdateDTO;
import com.nozomi.system_api.dto.response.ResponseStudentHasAssignmentDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedStudentHasAssignmentDTO;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentTypes;
import com.nozomi.system_api.repository.StudentHasAssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

public interface StudentHasAssignmentService {
    String createStudentAssignment(RequestStudentHasAssignmentDTO dto);
    void updateStudentAssignment(RequestStudentHasAssignmentUpdateDTO dto, String studentHasAssignmentId, StudentHasAssignmentTypes types);
    ResponseStudentHasAssignmentDTO findByStudentAndAssignmentIds(String studentId,String assignmentId);
    PaginatedStudentHasAssignmentDTO getAllCompletedAssignmentWithStudentMarks(String studentId, String intakeId, String contentTypeId, int page, int size);
}
