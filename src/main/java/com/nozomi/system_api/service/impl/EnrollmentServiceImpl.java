package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.request.RequestEnrollmentDTO;
import com.nozomi.system_api.dto.response.*;
import com.nozomi.system_api.dto.response.paginate.PaginatedEnrollmentDTO;
import com.nozomi.system_api.entity.*;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.*;
import com.nozomi.system_api.service.EnrollmentService;
import com.nozomi.system_api.util.FileDataHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.sql.rowset.serial.SerialBlob;
import java.sql.SQLException;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {
    private final StudentRepository studentRepository;
    private final IntakeRepository intakeRepository;
    private final EnrollmentRepository enrollmentRepo;
    private final FileDataHandler fileDataHandler;
    private final CourseStageRepository courseStageRepository;
    private final CourseStageContentRepository courseStageContentRepository;
    @Override
    public void createEnrollment(RequestEnrollmentDTO dto, String studentId, String intakeId) {

        if (dto == null) throw new EntryNotFoundException("Enrollment Data Not Found");
        else if(studentId.isEmpty() || intakeId.isEmpty()) throw new EntryNotFoundException("Student Id Or Intake Id Not Found");

        Optional<Student> selectedStudent = studentRepository.findById(studentId);
        if (selectedStudent.isEmpty()) throw new EntryNotFoundException("Student Data Not Found And Please Check Your Student Id");

        Optional<Intake> selectedIntake = intakeRepository.findById(intakeId);
        if (selectedIntake.isEmpty()) throw new EntryNotFoundException("Intake Data Not Found And Please Check Your Intake Id");

        enrollmentRepo.save(
                Enrollment.builder()
                        .propertyId(UUID.randomUUID().toString())
                        .createdDate(Instant.now())
                        .activeState(true)
                        .isMonthlyPaymentEnabled(dto.getIsMonthlyPaymentEnabled())
                        .isVerified(true)
                        .amount(dto.getAmount())
                        .courseCompleteness(dto.getCourseCompleteness())
                        .student(selectedStudent.get())
                        .course(selectedIntake.get().getCourse())
                        .intake(selectedIntake.get())
                        .build()
        );

    }

    @Override
    public PaginatedEnrollmentDTO getAllEnrollments(int page, int size) {
        if (size < 1) throw new EntryNotFoundException("Please provide a page size greater that 0");
        Pageable pageable = PageRequest.of(page,size);
        Page<Enrollment> all = enrollmentRepo.findAll(pageable);
        List<ResponseEnrollmentDTO> allEnrollments = all.getContent().stream()
                .map(this::convertToResponseEnrollmentDTO)
                .collect(Collectors.toList());
        return PaginatedEnrollmentDTO.builder()
                .count(enrollmentRepo.findAllCount())
                .dataList(allEnrollments)
                .build();
    }

    @Override
    public void changeActiveStatus(String enrollmentId) {
        if (enrollmentId.isEmpty()) throw new EntryNotFoundException("Enrollment Id Not Found");

        Optional<Enrollment> selectedEnrollment = enrollmentRepo.findById(enrollmentId);
        if (selectedEnrollment.isEmpty()) throw new EntryNotFoundException("Enrollment Not Found");

        Enrollment enrollment = selectedEnrollment.get();
        enrollment.setActiveState(!enrollment.getActiveState());
        enrollmentRepo.save(enrollment);
    }

    @Override
    public ResponseStudentCourseEnrollmentEligibilityDTO checkEnrollmentEligibility(String intakeId, String studentId) {
        Intake selectedIntake = intakeRepository.findById(intakeId).orElseThrow(() -> new EntryNotFoundException("Intake Id Not Found"));
        Student selectedStudent = studentRepository.findById(studentId).orElseThrow(() -> new EntryNotFoundException("Student Id Not Found"));

        Course course = selectedIntake.getCourse();


        boolean hasMetPrerequisites = studentHasCompletedCourse(selectedStudent, course.getPrerequisite());

        return ResponseStudentCourseEnrollmentEligibilityDTO.builder()
                .eligible(hasMetPrerequisites)
                .responseCourse(
                        hasMetPrerequisites ? null : ResponseCourseDTO.builder()
                                .name(course.getPrerequisite().getName())
                                .courseLevel(course.getPrerequisite().getCourseLevel().toString())
                                .activeStatus(course.getPrerequisite().getActiveStatus())
                                .propertyId(course.getPrerequisite().getPropertyId())
                                .description(course.getPrerequisite().getDescription())
                                .createdAt(course.getPrerequisite().getCreatedAt())
                                .updatedAt(course.getPrerequisite().getUpdatedAt())
                                .stagesCount(courseStageRepository.countCourseStagesByCourseId(course.getPropertyId()))
                                .lessonsCount(courseStageContentRepository.countCourseStagesContentByCourseId(course.getPropertyId()))
                                .assignmentCount(course.getAssigmentCount())
                                .prerequisite(course.getPrerequisite() != null ? ResponsePrerequisitesCourseDTO.builder().propertyId(course.getPrerequisite().getPropertyId()).name(course.getPrerequisite().getName()).build() : null)
                                .build()
                )
                .build();
    }

    private boolean studentHasCompletedCourse(Student student, Course prerequisiteCourse) {
        List<Enrollment> enrollmentList = enrollmentRepo.findAllByStudent_PropertyId(student.getPropertyId());

        if (enrollmentList.isEmpty() && prerequisiteCourse.getName().equals("N5")) return true;
        if (enrollmentList.isEmpty()) return false;

        return enrollmentList.stream().allMatch(
                        enrollment -> enrollment.getCourse().getName().equals(prerequisiteCourse.getName()) && enrollment.getCourseCompleteness()
        );
    }

    private ResponseEnrollmentDTO convertToResponseEnrollmentDTO(Enrollment enrollment){
        ResponseEnrollmentDTO dto = new ResponseEnrollmentDTO();
        try {
            dto =  ResponseEnrollmentDTO.builder()
                    .propertyId(enrollment.getPropertyId())
                    .createdDate(enrollment.getCreatedDate())
                    .activeState(enrollment.getActiveState())
                    .isMonthlyPaymentEnabled(enrollment.getIsMonthlyPaymentEnabled())
                    .isVerified(enrollment.getIsVerified())
                    .amount(enrollment.getAmount())
                    .courseCompleteness(enrollment.getCourseCompleteness())
                    .student(convertToResponseStudentDTO(enrollment.getStudent()))
                    .course(convertToResponseCourseDTO(enrollment.getCourse()))
                    .intake(convertToResponseIntakeDTO(enrollment.getIntake()))
                    .build();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return dto;
    }

    private ResponseStudentDTO convertToResponseStudentDTO(Student student){
        return ResponseStudentDTO.builder()
                .propertyId(student.getPropertyId())
                .nic(student.getNic())
                .dob(student.getDob())
                .email(student.getEmail())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .displayName(student.getDisplayName())
                .gender(student.getGender())
                .activeStatus(student.getActiveState())
                .city(student.getCity())
                .country(student.getCountry())
                .build();
    }

    private ResponseCourseDTO convertToResponseCourseDTO(Course course) throws SQLException {
        return ResponseCourseDTO.builder()
                .propertyId(course.getPropertyId())
                .name(course.getName())
                .description(course.getDescription())
                .duration(course.getDuration())
                .assignmentCount(course.getAssigmentCount())
                .activeStatus(course.getActiveStatus())
                .introVideoUrl(course.getIntroVideoUrl())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .courseLevel(course.getCourseLevel().toString())
                .courseThumbnail(fileDataHandler.blobToString(new SerialBlob(course.getCourseThumbnail().getResourceUrl())))
                .build();
    }

    private ResponseIntakeDTO convertToResponseIntakeDTO(Intake intake){
        return ResponseIntakeDTO.builder()
                .propertyId(intake.getPropertyId())
                .name(intake.getName())
                .intakeNumber(intake.getIntakeNumber())
                .intakeEndDate(intake.getIntakeEndDate())
                .availableSeats(intake.getAvailableSeats())
                .activeStatus(intake.isActiveStatus())
                .price(intake.getPrice())
                .isInstalmentEnabled(intake.isInstallmentEnabled())
                .build();
    }

//    private List<ResponseInstructorDTO> convertToResponseInstructorDTO(List<InstructorIntakeAssignation> instructors){
//        List<ResponseInstructorDTO> allData = new ArrayList<>();
//        for (InstructorIntakeAssignation instructor:instructors){
//            allData.add(
//                    ResponseInstructorDTO.builder()
//                            .propertyId(instructor.)
//                            .displayName(instructor.getDisplayName())
//                            .dob(instructor.getDob())
//                            .nic(instructor.getNic())
//                            .gender(instructor.getGender())
//                            .address(convertToResponseAddressDTO(instructor.getAddress()))
//                            .employment(convertToResponseEmploymentDTO(instructor.getEmploymentDetails()))
//                            .academicAndProfessionalBackground(convertToResponseAcademic(instructor.getAcademicAndProfessionalBackground()))
//                            .build()
//            );
//        }
//        return allData;
//    }
//
//    private ResponseAcademicAndProfessionalBackgroundDetailDTO convertToResponseAcademic(AcademicAndProfessionalBackground academicAndProfessionalBackground){
//        return ResponseAcademicAndProfessionalBackgroundDetailDTO.builder()
//                .highestQualification(academicAndProfessionalBackground.getHighestQualification())
//                .japaneseLanguageLevel(academicAndProfessionalBackground.getJapaneseLanguageLevel())
//                .teachingExperience(academicAndProfessionalBackground.getTeachingExperience())
//                .specialization(academicAndProfessionalBackground.getSpecialization())
//                .biography(academicAndProfessionalBackground.getBiography())
//                .build();
//    }
//
//    private ResponseEmploymentDetailDTO convertToResponseEmploymentDTO(EmploymentDetails employmentDetails){
//        return ResponseEmploymentDetailDTO.builder()
//                .employmentType(employmentDetails.getEmploymentType())
//                .designation(employmentDetails.getDesignation())
//                .dateJoined(employmentDetails.getDateJoined())
//                .activeStatus(employmentDetails.getActiveStatus())
//                .build();
//    }
//
//    private ResponseAddressDetailDTO convertToResponseAddressDTO(Address address){
//        return ResponseAddressDetailDTO.builder()
//                .street(address.getStreet())
//                .city(address.getCity())
//                .country(address.getCountry())
//                .district(address.getDistrict())
//                .postalCode(address.getPostalCode())
//                .province(address.getProvince())
//                .build();
//    }

}
