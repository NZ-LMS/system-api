package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.request.RequestIntakeInstalmentDTO;
import com.nozomi.system_api.dto.response.ResponseIntakeInstallmentDTO;
import com.nozomi.system_api.entity.Intake;
import com.nozomi.system_api.entity.IntakeInstallment;
import com.nozomi.system_api.exception.BadRequestException;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.IntakeInstalmentRepository;
import com.nozomi.system_api.repository.IntakeRepository;
import com.nozomi.system_api.service.IntakeInstalmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Transactional
public class IntakeInstalmentServiceImpl implements IntakeInstalmentService {

    private final IntakeInstalmentRepository installmentRepo;
    private final IntakeRepository intakeRepo;

    @Override
    public void create(RequestIntakeInstalmentDTO dto) {
        Intake intake = intakeRepo.findById(dto.getIntakeId())
                .orElseThrow(() -> new EntryNotFoundException("Intake not found"));

        if (!intake.isInstallmentEnabled()) throw new BadRequestException("Intake not allow for installment options");

        BigDecimal existingTotal = installmentRepo.getTotalAmountByIntakeId(dto.getIntakeId());
        BigDecimal newTotal = existingTotal.add(dto.getAmount());

        if (newTotal.compareTo(intake.getPrice()) > 0) throw new BadRequestException("Total installment amount exceeds the intake price!");


        IntakeInstallment installment = mapToIntakeInstallment(dto, intake);
        installmentRepo.save(installment);
    }

    @Override
    public void update(RequestIntakeInstalmentDTO dto, String installmentId) {

        Intake intake = intakeRepo.findById(dto.getIntakeId())
                .orElseThrow(() -> new EntryNotFoundException("Intake not found"));

        IntakeInstallment installment = installmentRepo.findById(installmentId)
                .orElseThrow(() -> new EntryNotFoundException("Installment not found"));

        BigDecimal existingTotal = installmentRepo.getTotalAmountByIntakeId(dto.getIntakeId());
        BigDecimal valueAfterSub = existingTotal.subtract(installment.getAmount());

        if (valueAfterSub.add(dto.getAmount()).compareTo(intake.getPrice()) > 0)  throw new BadRequestException("Total installment amount exceeds the intake price!");


        installment.setInstallmentNumber(dto.getInstallmentNumber());
        installment.setStartDate(dto.getStartDate());
        installment.setEndDate(dto.getEndDate());
        installment.setAmount(dto.getAmount());

        installmentRepo.save(installment);
    }

    @Override
    public void delete(String installmentId) {
        if (!installmentRepo.existsById(installmentId)) throw new EntryNotFoundException("Installment not found");

        installmentRepo.deleteById(installmentId);
    }

    @Override
    public void changeStatus(String installmentId) {
        IntakeInstallment installment = installmentRepo.findById(installmentId)
                .orElseThrow(() -> new EntryNotFoundException("Installment not found"));

        installment.setStatus(!installment.isStatus());

        installmentRepo.save(installment);

//        List<IntakeInstallment> all = installmentRepo.findAll();
//        LocalDate today = LocalDate.now();
//
//        for (IntakeInstallment installment : all) {
//            boolean isActive = !today.isBefore(installment.getStartDate()) &&
//                    !today.isAfter(installment.getEndDate());
//
//            if (installment.isStatus() != isActive) {
//                installment.setStatus(isActive);
//                installmentRepo.save(installment);
//            }
//        }
    }

    @Override
    public List<ResponseIntakeInstallmentDTO> findInstallmentsByIntake(String intakeId) {
        return installmentRepo.findByIntake_PropertyId(intakeId).stream()
                .map(IntakeInstalmentServiceImpl::mapToResponseIntakeInstallmentDTO)
                .toList();
    }

    @Override
    public ResponseIntakeInstallmentDTO findInstallmentById(String installmentId) {
        IntakeInstallment installment = installmentRepo.findById(installmentId)
                .orElseThrow(() -> new EntryNotFoundException("Installment not found"));

        return mapToResponseIntakeInstallmentDTO(installment);
    }

    private static IntakeInstallment mapToIntakeInstallment(RequestIntakeInstalmentDTO dto, Intake intake) {
        return IntakeInstallment.builder()
                .propertyId(UUID.randomUUID().toString())
                .installmentNumber(dto.getInstallmentNumber())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .amount(dto.getAmount())
                .status(false) // default to false, updated by scheduler or manual changeStatus()
                .intake(intake)
                .build();
    }

    private static ResponseIntakeInstallmentDTO mapToResponseIntakeInstallmentDTO(IntakeInstallment installment) {
        return ResponseIntakeInstallmentDTO.builder()
                .propertyId(installment.getPropertyId())
                .installmentNumber(installment.getInstallmentNumber())
                .startDate(installment.getStartDate())
                .endDate(installment.getEndDate())
                .amount(installment.getAmount())
                .status(installment.isStatus())
                .intakeId(installment.getIntake().getPropertyId())
                .build();
    }
}

