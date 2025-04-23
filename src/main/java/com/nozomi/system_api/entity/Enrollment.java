package com.nozomi.system_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "registration")
public class Enrollment {

    @Id
    @Column(name = "property_id", length = 80, nullable = false)
    private String propertyId;

    @Column(name = "created_date", nullable = false)
    private Instant createdDate;

    @Column(name = "active_state", columnDefinition = "TINYINT")
    private Boolean activeState;

    @Column(name = "is_monthly_payment_enabled", columnDefinition = "TINYINT")
    private Boolean isMonthlyPaymentEnabled;

    @Column(name = "is_verified", columnDefinition = "TINYINT")
    private Boolean isVerified;

    @Column(name = "amount", precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "course_completeness", columnDefinition = "TINYINT")
    private Boolean courseCompleteness;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_property_id", referencedColumnName = "property_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", referencedColumnName = "property_id", nullable = false)
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "intake_id", referencedColumnName = "property_id", nullable = false)
    private Intake intake;

}
