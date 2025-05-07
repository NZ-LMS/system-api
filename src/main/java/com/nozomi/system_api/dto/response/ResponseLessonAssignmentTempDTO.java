package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.AssignmentQuestionTemp;
import lombok.*;

import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ResponseLessonAssignmentTempDTO {
    private String propertyId;
    private Double time;
    private Double currentTime;
    private Long currentIndex;
    private Boolean backwardAvailable;
    private Boolean halfMarksForMultipleAnswers;
    private Boolean finalAssignment;
    List<ResponseAssignmentQuestionTempDTO> assignmentQuestionTemps;
}
