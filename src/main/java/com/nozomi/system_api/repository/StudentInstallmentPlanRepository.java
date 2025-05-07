package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.StudentInstallmentPlan;
import com.nozomi.system_api.entity.Intake;
import com.nozomi.system_api.entity.Student;
import com.nozomi.system_api.entity.StudentInstallmentPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentInstallmentPlanRepository extends JpaRepository<StudentInstallmentPlan, String> {


    List<StudentInstallmentPlan> findByInstallment_Intake(Intake installmentIntake);

}
