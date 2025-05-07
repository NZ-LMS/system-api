package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.AssignmentQuestion;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class RequestAssignmentSubQuestionDTO {
    private String question;
    private Long orderIndex;
    private List<RequestAssignmentAnswersDTO> answers;
}
