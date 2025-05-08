package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.AssignmentQuestionTemp;
import com.nozomi.system_api.entity.LessonAssignment;
import com.nozomi.system_api.entity.Student;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class RequestLessonAssignmentTempDTO {
    private Boolean backwardAvailable;
    private Boolean halfMarksForMultipleAnswers;
    private Boolean finalAssignment;
    List<RequestAssignmentQuestionTempDTO> assignmentQuestionTemps;
}
