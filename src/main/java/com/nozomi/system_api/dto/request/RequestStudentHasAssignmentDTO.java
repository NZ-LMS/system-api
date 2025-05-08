package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.LessonAssignment;
import com.nozomi.system_api.entity.Student;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentTypes;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class RequestStudentHasAssignmentDTO {
    private String studentId;
    private String assignmentId;
}
