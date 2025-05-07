package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.AssignmentQuestionAnswerTemp;
import com.nozomi.system_api.entity.AssignmentQuestionTemp;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RequestAssignmentSubQuestionTempDTO {
    private String question;
    private Long orderIndex;
    private List<RequestAssignmentQuestionAnswerTempDTO> assignmentQuestionAnswerTemps;
}
