package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.response.ResponseStudentInstallmentPlanDTO;
import com.nozomi.system_api.repository.StudentInstallmentPlanRepository;
import com.nozomi.system_api.service.StudentInstallmentPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor
public class StudentInstallmentPlanServiceImpl implements StudentInstallmentPlanService {

    private final StudentInstallmentPlanRepository studentInstallmentPlanRepository;

    @Override
    public List<ResponseStudentInstallmentPlanDTO> getStudentInstallmentPlans(String studentId, String intakeId) {
        return studentInstallmentPlanRepository.findStudentInstallmentPlansByPayment_Student_PropertyIdAndInstallment_Intake_PropertyId(studentId, intakeId)
                .stream()
                .map(
                        studentInstallmentPlan -> ResponseStudentInstallmentPlanDTO.builder()
                                .propertyId(studentInstallmentPlan.getPropertyId())
                                .startDate(studentInstallmentPlan.getInstallment().getStartDate())
                                .endDate(studentInstallmentPlan.getInstallment().getEndDate())
                                .installmentNumber(studentInstallmentPlan.getInstallment().getInstallmentNumber())
                                .paidAt(studentInstallmentPlan.getPaidAt())
                                .status(studentInstallmentPlan.getStatus())
                                .amount(studentInstallmentPlan.getInstallment().getAmount())
                                .build()
                ).toList();
    }
}
