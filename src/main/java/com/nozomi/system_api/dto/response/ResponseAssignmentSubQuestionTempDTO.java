package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.dto.request.RequestAssignmentQuestionAnswerTempDTO;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ResponseAssignmentSubQuestionTempDTO {
    private String propertyId;
    private String question;
    private Long orderIndex;
    private List<ResponseAssignmentQuestionAnswerTempDTO> assignmentQuestionAnswerTemps;
}
