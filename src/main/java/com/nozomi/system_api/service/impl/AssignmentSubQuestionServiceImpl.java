package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.response.ResponseAssignmentQuestionAnswerDTO;
import com.nozomi.system_api.dto.response.ResponseAssignmentSubQuestionDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedAssignmentSubQuestionDTO;
import com.nozomi.system_api.entity.AssignmentQuestionAnswer;
import com.nozomi.system_api.entity.AssignmentSubQuestion;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.AssignmentSubQuestionRepository;
import com.nozomi.system_api.service.AssignmentSubQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentSubQuestionServiceImpl implements AssignmentSubQuestionService {
    private final AssignmentSubQuestionRepository assignmentSubQuestionRepository;
    @Override
    public PaginatedAssignmentSubQuestionDTO getAllByQuestionId(String questionId, int page, int size) {
        if (questionId.isEmpty()) throw new EntryNotFoundException("Question Id Not Found");
        if (size < 1) throw new EntryNotFoundException("Page Size must not be less than 1");

        Pageable pageable = PageRequest.of(page,size);

        List<AssignmentSubQuestion> allData = assignmentSubQuestionRepository.findAllByAssignmentQuestionId(questionId, pageable);
        if (allData.isEmpty()) throw new EntryNotFoundException("Sub Question Data Not Found");

        List<ResponseAssignmentSubQuestionDTO> finalData = new ArrayList<>();
        for (AssignmentSubQuestion s : allData) {
            finalData.add(
                    ResponseAssignmentSubQuestionDTO.builder()
                            .propertyId(s.getPropertyId())
                            .question(s.getQuestion())
                            .answers(convertToQuestionAnswers(s.getAssignmentQuestionAnswers()))
                            .build()
            );
        }
        return PaginatedAssignmentSubQuestionDTO.builder()
                .count(assignmentSubQuestionRepository.findAllCount(questionId))
                .dataList(finalData)
                .build();
    }
    private List<ResponseAssignmentQuestionAnswerDTO> convertToQuestionAnswers(List<AssignmentQuestionAnswer> assignmentQuestionAnswers) {
        List<ResponseAssignmentQuestionAnswerDTO> finalData = new ArrayList<>();
        for (AssignmentQuestionAnswer n : assignmentQuestionAnswers) {
            finalData.add(
                    ResponseAssignmentQuestionAnswerDTO.builder()
                            .propertyId(n.getPropertyId())
                            .answer(n.getAnswer())
                            .isCorrect(n.isCorrect())
                            .build()
            );
        }
        return finalData;
    }
}
