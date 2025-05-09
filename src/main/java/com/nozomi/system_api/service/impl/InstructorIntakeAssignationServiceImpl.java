package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.request.RequestInstructorIntakeAssignationDTO;
import com.nozomi.system_api.dto.response.ResponseInstructorIntakeAssignationDTO;
import com.nozomi.system_api.dto.response.paginate.PaginateInstructorAssigmentDTO;
import com.nozomi.system_api.entity.*;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.InstructorIntakeAssignationRepository;
import com.nozomi.system_api.repository.InstructorRepository;
import com.nozomi.system_api.repository.IntakeRepository;
import com.nozomi.system_api.service.InstructorIntakeAssignationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InstructorIntakeAssignationServiceImpl implements InstructorIntakeAssignationService {

    private final InstructorIntakeAssignationRepository instructorIntakeAssignationRepository;
    private final InstructorRepository instructorRepository;
    private final IntakeRepository intakeRepository;
    private final InstructorServiceImpl instructorService;

    @Override
    public void create(RequestInstructorIntakeAssignationDTO dto) {
        Instructor instructor = instructorRepository.findById(dto.getInstructorId())
                .orElseThrow(() -> new EntryNotFoundException("Instructor not found"));
        Intake intake = intakeRepository.findById(dto.getIntakeId())
                .orElseThrow(() -> new EntryNotFoundException("Intake not found"));

        InstructorIntakeAssignationKey key = new InstructorIntakeAssignationKey(
                dto.getInstructorId(), dto.getIntakeId());

        InstructorIntakeAssignation assignation = InstructorIntakeAssignation.builder()
                .instructorIntakeAssignationKey(key)
                .instructor(instructor)
                .intake(intake)
                .activeStatus(true)
                .build();

        instructorIntakeAssignationRepository.save(assignation);
    }

    @Override
    public void update(RequestInstructorIntakeAssignationDTO dto, String instructorId, String intakeId) {


        InstructorIntakeAssignationKey key = InstructorIntakeAssignationKey.builder().instructorId(instructorId).intakeId(intakeId).build();
        InstructorIntakeAssignation assignation = instructorIntakeAssignationRepository.findById(key)
                .orElseThrow(() -> new EntryNotFoundException("Assignation not found"));

        instructorIntakeAssignationRepository.save(assignation);
    }

    @Override
    public void delete(String instructorId,String intakeId) {
        InstructorIntakeAssignationKey key = InstructorIntakeAssignationKey.builder().instructorId(instructorId).intakeId(intakeId).build();
        InstructorIntakeAssignation assignation = instructorIntakeAssignationRepository.findById(key)
                .orElseThrow(() -> new EntryNotFoundException("Assignation not found"));

        instructorIntakeAssignationRepository.deleteById(key);
    }

    @Override
    public void changeStatus(String instructorId, String intakeId) {
        InstructorIntakeAssignationKey key = InstructorIntakeAssignationKey.builder().instructorId(instructorId).intakeId(intakeId).build();
        InstructorIntakeAssignation assignation = instructorIntakeAssignationRepository.findById(key)
                .orElseThrow(() -> new EntryNotFoundException("Assignation not found"));

        assignation.setActiveStatus(!assignation.getActiveStatus());
        instructorIntakeAssignationRepository.save(assignation);


    }

    @Override
    public PaginateInstructorAssigmentDTO findAll(String searchText, int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        Page<InstructorIntakeAssignation> page = instructorIntakeAssignationRepository.searchAssignation(searchText, pageable);

        List<ResponseInstructorIntakeAssignationDTO> dataList = page.stream().map(assignation ->
                ResponseInstructorIntakeAssignationDTO.builder()
                        .propertyId(assignation.getInstructorIntakeAssignationKey().getInstructorId() + "-" +
                                assignation.getInstructorIntakeAssignationKey().getIntakeId())
                        .instructorId(assignation.getInstructor().getPropertyId())
                        .instructorName(assignation.getInstructor().getDisplayName())
                        .instructorEmail(assignation.getInstructor().getEmail())
                        .instructorDob(assignation.getInstructor().getDob())
                        .instructorGender(assignation.getInstructor().getGender())
                        .instructorNic(assignation.getInstructor().getNic())
                        .applicationUser(instructorService.mapToResponseApplicationUserDTO(assignation.getInstructor().getApplicationUser()))
                        .academicAndProfessionalBackground(instructorService.mapToResponseAcademicAndProfessionalBackgroundDetailDTO(assignation.getInstructor().getAcademicAndProfessionalBackground()))
                        .intakeId(assignation.getIntake().getPropertyId())
                        .intakeName(assignation.getIntake().getName())
                        .build()
        ).toList();

        return PaginateInstructorAssigmentDTO.builder()
                .count(page.getTotalElements())
                .dataList(dataList)
                .build();
    }
}
