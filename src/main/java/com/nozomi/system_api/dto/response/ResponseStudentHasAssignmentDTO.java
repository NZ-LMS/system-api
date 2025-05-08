package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.LessonAssignment;
import com.nozomi.system_api.entity.Student;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentTypes;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseStudentHasAssignmentDTO {
    private String propertyId;
    private StudentHasAssignmentMarksTypes marksType;
    private Long fullMarks;
    private Long correctQuestionCount;
    private Long inCorrectQuestionCount;
    private StudentHasAssignmentTypes displayStatus;
}
