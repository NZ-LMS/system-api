package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.Course;
import com.nozomi.system_api.entity.Intake;
import com.nozomi.system_api.entity.Student;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RequestEnrollmentDTO {
    private Boolean isMonthlyPaymentEnabled;
    private BigDecimal amount;
    private Boolean courseCompleteness;
}
