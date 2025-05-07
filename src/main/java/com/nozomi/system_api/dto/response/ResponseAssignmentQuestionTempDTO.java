package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.dto.request.RequestAssignmentSubQuestionDTO;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseAssignmentQuestionTempDTO {
    private String propertyId;
    private String assignmentQuestionImage;
    private String assignmentQuestionRecording;
    private String paragraph;
    private Long orderIndex;
    private List<ResponseAssignmentSubQuestionTempDTO> assignmentSubQuestionTemps;
}
