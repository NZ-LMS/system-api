package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.LessonAssignment;
import com.nozomi.system_api.entity.Student;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentTypes;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseStudentHasAssignmentDTO {
    private String propertyId;
    private StudentHasAssignmentMarksTypes marksType;
    private int passValue;
    private Long fullMarks;
    private Instant updateAt;
    private StudentHasAssignmentTypes displayStatus;
}
