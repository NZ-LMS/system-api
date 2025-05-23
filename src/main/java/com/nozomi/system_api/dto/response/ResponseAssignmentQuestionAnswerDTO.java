package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.AssignmentSubQuestion;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseAssignmentQuestionAnswerDTO {
    private String propertyId;
    private String answer;
    private Boolean isCorrect;
}
