package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestAssignmentQuestionDTO;
import com.nozomi.system_api.dto.response.ResponseAssignmentQuestionDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedAssignmentQuestionDTO;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

public interface AssignmentQuestionService {
    String createQuestions(RequestAssignmentQuestionDTO dto, String assignmentId);

    void updateQuestion(RequestAssignmentQuestionDTO dto, String questionId);

    PaginatedAssignmentQuestionDTO getAllQuestionsByAssignmentId(String assignmentId,int page,int size);

    PaginatedAssignmentQuestionDTO getAllQuestionsByAssignmentIdWithoutPagination(String assignmentId);

    ResponseAssignmentQuestionDTO findById(String questionId);

    void deleteAssignmentQuestion(String questionId);
}
