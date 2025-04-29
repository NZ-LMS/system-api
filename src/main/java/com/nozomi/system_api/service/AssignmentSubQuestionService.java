package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.paginate.PaginatedAssignmentSubQuestionDTO;

public interface AssignmentSubQuestionService {
    PaginatedAssignmentSubQuestionDTO getAllByQuestionId(String questionId,int page, int size);
}
