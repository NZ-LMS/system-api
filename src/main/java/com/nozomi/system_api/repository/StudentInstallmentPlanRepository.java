package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.*;
import com.nozomi.system_api.entity.StudentInstallmentPlan;
import com.nozomi.system_api.entity.enums.PaymentStatus;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentInstallmentPlanRepository extends JpaRepository<StudentInstallmentPlan, String> {


    List<StudentInstallmentPlan> findByInstallment_Intake(Intake installmentIntake);

    @Query(
            "select s from StudentInstallmentPlan s where s.payment.propertyId = :paymentId"
    )
    Optional<StudentInstallmentPlan> findStudentInstallmentPlanByPayment(@Param("paymentId") String paymentId);

    List<StudentInstallmentPlan> findStudentInstallmentPlansByPayment_Student_PropertyIdAndInstallment_Intake_PropertyId(String paymentStudentPropertyId, String installmentIntakePropertyId);

    List<StudentInstallmentPlan> findStudentInstallmentPlansByIntake_PropertyIdAndStudent_PropertyId(String intakePropertyId, String studentPropertyId, Sort sort);

    Optional<StudentInstallmentPlan> findTopByStatusOrderByPaidAtDesc(PaymentStatus status);

    Optional<StudentInstallmentPlan> findByInstallment_InstallmentNumberAndStudent_PropertyIdAndIntake_PropertyId(int installmentInstallmentNumber, String studentPropertyId, String intakePropertyId);
}
