package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import jakarta.persistence.Column;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RequestStudentHasAssignmentUpdateDTO {
    private Long fullMarks;
    private Long correctQuestionCount;
    private Long inCorrectQuestionCount;
    private StudentHasAssignmentMarksTypes marksType;
}
