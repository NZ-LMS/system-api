package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.response.*;
import com.nozomi.system_api.entity.*;
import com.nozomi.system_api.entity.enums.Specialization;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.EnrollmentRepository;
import com.nozomi.system_api.repository.IntakeRepository;
import com.nozomi.system_api.repository.LessonAssignmentRepository;
import com.nozomi.system_api.repository.StudentRepository;
import com.nozomi.system_api.service.DashboardService;
import com.nozomi.system_api.service.EnrollmentService;
import com.nozomi.system_api.util.FileDataHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final IntakeRepository intakeRepository;
    private final LessonAssignmentRepository lessonAssignmentRepository;
    private final FileDataHandler fileDataHandler;

    @Override
    public List<ResponseStudentDashboardViewEnrolledCourseDTO> getStudentEnrolledCourses(String studentId) {
        studentRepository.findById(studentId).orElseThrow(() -> new EntryNotFoundException("Student not found"));
        return enrollmentRepository.getEnrollmentByStudent_PropertyId(studentId, Sort.by("createdDate").descending())
                .stream()
                .map(
                        enrollment -> ResponseStudentDashboardViewEnrolledCourseDTO.builder()
                                .courseName(enrollment.getCourse().getName())
                                .courseId(enrollment.getCourse().getPropertyId())
                                .intakeName(enrollment.getIntake().getName())
                                .intakeId(enrollment.getIntake().getPropertyId())
                                .build()
                ).toList();

    }

    @Override
    public ResponseStudentDashboardDetailDTO getStudentDashboardDetail(String studentId, String intakeId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new EntryNotFoundException("Student not found"));
        Intake intake = null;

        if (intakeId.isEmpty()) {
            Optional<Enrollment> topEnrollment = enrollmentRepository.getTopByStudentOrderByCreatedDateDesc(student);
            intake = topEnrollment.map(Enrollment::getIntake).orElse(null);
        }else {
            intake = intakeRepository.findById(intakeId).orElseThrow(() -> new EntryNotFoundException("Intake not found"));
        }

        if (intake == null){
            return ResponseStudentDashboardDetailDTO.builder()
                    .assigmentMarksDetailList(List.of())
                    .courseOverview(ResponseStudentDashboardCourseOverviewDTO.builder()
                            .courseName("")
                            .progress(0)
                            .instructors(List.of())
                            .duration("")
                            .assigmentCount(0)
                            .status("")
                            .build())
                    .statCards(ResponseStudentDashboardStatCardDetailDTO.builder()
                            .programCount(0)
                            .progress(0)
                            .assigmentCount(0)
                            .stageCount(0)
                            .build())
                    .build();
        }

        Enrollment enrollment = enrollmentRepository.getEnrollmentByStudentAndIntake(student.getPropertyId(), intake.getPropertyId()).orElseThrow(() -> new EntryNotFoundException("Enrollment not found"));


        return ResponseStudentDashboardDetailDTO.builder()
                .assigmentMarksDetailList(getAssigmentMarksDetailList(studentId, intakeId))
                .courseOverview(getCourseOverviewDetails(enrollment))
                .statCards(getStudentStatCardDetail(student, intake, enrollment))
                .build();
    }


    private List<ResponseStudentDashboardAssigmentMarksDetailDTO> getAssigmentMarksDetailList(String studentId, String intakeId) {

        List<ResponseStudentDashboardAssigmentMarksDetailDTO> assigmentMarksDetailDTOList = new ArrayList<>();

        for (Specialization specialization: Arrays.stream(Specialization.values()).toList()){
            ArrayList<Long> marks = new ArrayList<>();
            ArrayList<String> name = new ArrayList<>();

            if (intakeId == null){
                assigmentMarksDetailDTOList.add(
                        ResponseStudentDashboardAssigmentMarksDetailDTO.builder()
                                .assigmentType(specialization)
                                .marks(marks)
                                .name(name)
                                .build()
                );
            }else {
                for (LessonAssignment assignment : lessonAssignmentRepository.findByStudentIdAndIntakeIdAndCourseContentType(studentId, intakeId, specialization.name())) {
                    List<StudentHasAssignment> studentHasPassedAssignments = assignment.getStudentHasAssignments()
                            .stream()
                            .filter(
                                    studentHasAssignment ->
                                            studentHasAssignment.getStudent().getPropertyId().equals(studentId) && (studentHasAssignment.getMarksType() == StudentHasAssignmentMarksTypes.PASSED)
                            ).toList();
                    studentHasPassedAssignments.forEach(
                            studentHasAssignment -> {
                                marks.add(studentHasAssignment.getFullMarks());
                                name.add(studentHasAssignment.getAssignment().getTitle());
                            }
                    );

                }

                assigmentMarksDetailDTOList.add(
                        ResponseStudentDashboardAssigmentMarksDetailDTO.builder()
                                .assigmentType(specialization)
                                .marks(marks)
                                .name(name)
                                .build()
                );
            }
        }

        return assigmentMarksDetailDTOList;
    }

    private ResponseStudentDashboardCourseOverviewDTO getCourseOverviewDetails(Enrollment enrollment) {

        return ResponseStudentDashboardCourseOverviewDTO.builder()
                .courseName(enrollment.getCourse().getName())
                .progress(enrollment.getProgress())
                .instructors(
                        enrollment.getIntake().getInstructorIntakeAssignations()
                                .stream()
                                .map(
                                        instructorIntakeAssignation -> ResponseStudentDashboardViewInstructorDetailDTO.builder()
                                                .instructorId(instructorIntakeAssignation.getInstructor().getPropertyId())
                                                .instructorName(instructorIntakeAssignation.getInstructor().getDisplayName())
                                                .instructorAvatar(instructorIntakeAssignation.getInstructor().getApplicationUser() != null ? fileDataHandler.byteArrayToString(instructorIntakeAssignation.getInstructor().getApplicationUser().getApplicationUserAvatar().getResourceUrl()) : null)
                                                .build()
                                ).toList()
                )
                .duration(enrollment.getCourse().getDuration() + " weeks")
                .assigmentCount(enrollment.getCourse().getAssigmentCount())
                .status(enrollment.getIntake().getStatus().toString())
                .build();
    }

    private ResponseStudentDashboardStatCardDetailDTO getStudentStatCardDetail(Student student, Intake intake, Enrollment enrollment) {

        return ResponseStudentDashboardStatCardDetailDTO.builder()
                .programCount((int) enrollmentRepository.countByStudentAndIntake(student, intake))
                .assigmentCount(enrollment.getCourse().getAssigmentCount())
                .progress(enrollment.getProgress())
                .stageCount(enrollment.getCourse().getCourseStages().size())
                .build();
    }

}
