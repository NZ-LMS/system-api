package com.nozomi.system_api.dto.request;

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
@ToString
public class RequestAssignmentAnswersDTO {
    private String answer;
    private Boolean isCorrect;
    private Boolean isStudentSelect;
}
