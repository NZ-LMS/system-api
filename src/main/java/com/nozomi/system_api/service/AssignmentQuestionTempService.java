package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestAssignmentQuestionDTO;
import com.nozomi.system_api.dto.request.RequestAssignmentQuestionTempDTO;
import com.nozomi.system_api.dto.request.RequestLessonAssignmentTempDTO;
import com.nozomi.system_api.dto.response.ResponseAssignmentQuestionTempDTO;
import com.nozomi.system_api.dto.response.ResponseLessonAssignmentTempDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedAssignmentQuestionTempDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedAssignmentQuestionTempOrderIndexDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedLessonAssignmentDTO;
import com.nozomi.system_api.entity.enums.LessonAssignmentTempDidTypes;

import java.util.Set;

public interface AssignmentQuestionTempService {
    void createQuestionsTemp(RequestLessonAssignmentTempDTO dto, String studentId, String assignmentId);
    ResponseLessonAssignmentTempDTO getAllAssignmentData(String studentId, String assignmentId);
    ResponseAssignmentQuestionTempDTO getQuestionsOneByOne(String assignmentTempId, int index);
    PaginatedAssignmentQuestionTempOrderIndexDTO getQuestionCount(String assignmentTempId);
    void changeCurrentTime(String assignmentTempId,Double currentTime);
    void changeCurrentIndex(String assignmentTempId,int currentIndex);
    int getCurrentIndex(String assignmentTempId);
    void changeFilledStatus(String assignmentTempId, int orderIndex, LessonAssignmentTempDidTypes type);
    void changeAnswerSelectState(String answerId);
}
