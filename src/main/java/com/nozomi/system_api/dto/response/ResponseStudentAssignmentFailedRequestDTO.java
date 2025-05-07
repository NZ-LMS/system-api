package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.LessonAssignment;
import com.nozomi.system_api.entity.Student;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseStudentAssignmentFailedRequestDTO {
    private String propertyId;
    private Boolean isRequestAccepted;
}
