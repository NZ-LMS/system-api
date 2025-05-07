package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponseStudentAssignmentFailedRequestDTO;

public interface StudentAssignmentFailedRequestService {
    void createRequest(String studentId,String assignmentId);
    void acceptRequest(String requestId);
    ResponseStudentAssignmentFailedRequestDTO findByStudentAndAssignmentIds(String studentId,String assignmentId);
}
