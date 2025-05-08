package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.AssignmentSubQuestionTemp;
import com.nozomi.system_api.entity.LessonAssignment;
import com.nozomi.system_api.entity.Student;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RequestAssignmentQuestionTempDTO {
    private String assignmentQuestionImage;
    private String assignmentQuestionRecording;
    private String paragraph;
    private Long orderIndex;
    private List<RequestAssignmentSubQuestionDTO> assignmentSubQuestionTemps;
}
