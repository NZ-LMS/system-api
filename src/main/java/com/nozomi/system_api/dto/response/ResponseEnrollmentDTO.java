package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.Course;
import com.nozomi.system_api.entity.Intake;
import com.nozomi.system_api.entity.Student;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseEnrollmentDTO {
    private String propertyId;

    private Instant createdDate;

    private Boolean activeState;

    private Boolean isMonthlyPaymentEnabled;

    private Boolean isVerified;

    private BigDecimal amount;

    private Boolean courseCompleteness;

    private ResponseStudentDTO student;

    private ResponseCourseDTO course;

    private ResponseIntakeDTO intake;
}
