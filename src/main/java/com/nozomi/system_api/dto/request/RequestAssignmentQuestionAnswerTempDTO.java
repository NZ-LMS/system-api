package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.AssignmentSubQuestionTemp;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RequestAssignmentQuestionAnswerTempDTO {
    private String answer;
    private Boolean isCorrect;
    private Boolean isStudentSelect;
}
