package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.request.RequestStudentHasAssignmentDTO;
import com.nozomi.system_api.dto.request.RequestStudentHasAssignmentUpdateDTO;
import com.nozomi.system_api.dto.response.ResponseStudentHasAssignmentDTO;
import com.nozomi.system_api.entity.LessonAssignment;
import com.nozomi.system_api.entity.Student;
import com.nozomi.system_api.entity.StudentHasAssignment;
import com.nozomi.system_api.entity.StudentHasAssignmentStatusTracker;
import com.nozomi.system_api.entity.embedded.StudentAssignmentId;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentTypes;
import com.nozomi.system_api.exception.DuplicateEntryException;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.LessonAssignmentRepository;
import com.nozomi.system_api.repository.StudentHasAssignmentRepository;
import com.nozomi.system_api.repository.StudentHasAssignmentStatusTrackerRepository;
import com.nozomi.system_api.repository.StudentRepository;
import com.nozomi.system_api.service.StudentHasAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentHasAssignmentServiceImpl implements StudentHasAssignmentService {
    private final StudentHasAssignmentRepository studentHasAssignmentRepository;
    private final StudentHasAssignmentStatusTrackerRepository studentHasAssignmentStatusTrackerRepository;
    private final StudentRepository studentRepository;
    private final LessonAssignmentRepository lessonAssignmentRepository;
    @Override
    public String createStudentAssignment(RequestStudentHasAssignmentDTO dto) {
        if (dto == null) throw new EntryNotFoundException("Dto data not found");

        Optional<Student> selectedStudent = studentRepository.findById(dto.getStudentId());
        if (selectedStudent.isEmpty()) throw new EntryNotFoundException("Student data not found and please check your student id");

        Optional<LessonAssignment> selectedAssignment = lessonAssignmentRepository.findById(dto.getAssignmentId());
        if (selectedAssignment.isEmpty()) throw new EntryNotFoundException("Assignment data not found and please check your assignment id");

        Optional<StudentHasAssignmentStatusTracker> selectedStudentAssignmentTracker = studentHasAssignmentStatusTrackerRepository.findByStudentAssignmentIdStudentIdAndStudentAssignmentIdAssignmentId(dto.getStudentId(), dto.getAssignmentId());

        String studentAssignmentId = null;

        if (selectedStudentAssignmentTracker.isEmpty() || selectedStudentAssignmentTracker.get().getIsRepeatedAccepted().equals(Boolean.TRUE)){
            StudentHasAssignment savedStudentHasAssignment = StudentHasAssignment.builder()
                    .propertyId(UUID.randomUUID().toString())
                    .student(selectedStudent.get())
                    .assignment(selectedAssignment.get())
                    .createdAt(Instant.now())
                    .marksType(StudentHasAssignmentMarksTypes.PENDING)
                    .statusType(StudentHasAssignmentTypes.INCOMPLETED)
                    .build();

            studentHasAssignmentRepository.save(savedStudentHasAssignment);
            studentAssignmentId = savedStudentHasAssignment.getPropertyId();
        }else {
            throw new DuplicateEntryException("You cannot do this assignment again. Because you already did this assignment. " +
                    "If you need to do this assignment again, you should request first");
        }

        if (selectedStudentAssignmentTracker.isPresent()){
            if (selectedStudentAssignmentTracker.get().getIsRepeatedAccepted()){
                selectedStudentAssignmentTracker.get().setIsRepeatedAccepted(false);
                studentHasAssignmentStatusTrackerRepository.save(selectedStudentAssignmentTracker.get());
            }
        }else {
            studentHasAssignmentStatusTrackerRepository.save(
                    StudentHasAssignmentStatusTracker.builder()
                            .studentAssignmentId(StudentAssignmentId.builder()
                                    .studentId(dto.getStudentId())
                                    .assignmentId(dto.getAssignmentId())
                                    .build())
                            .isRepeatedAccepted(false)
                            .attemps(1L)
                            .build()
            );
        }

        return studentAssignmentId;
    }

    @Override
    public void updateStudentAssignment(RequestStudentHasAssignmentUpdateDTO dto, String studentHasAssignmentId) {
        if (dto == null) throw new EntryNotFoundException("Dto data not found");
        if (studentHasAssignmentId.isEmpty()) throw new EntryNotFoundException("Student has assignment id not found");

        Optional<StudentHasAssignment> selectedStudentHasAssignment = studentHasAssignmentRepository.findById(studentHasAssignmentId);
        if (selectedStudentHasAssignment.isEmpty())
            throw new EntryNotFoundException("Student has assignment data not found and please check your student has assignment id");

        selectedStudentHasAssignment.get().setFullMarks(dto.getFullMarks());
        selectedStudentHasAssignment.get().setCorrectQuestionCount(dto.getCorrectQuestionCount());
        selectedStudentHasAssignment.get().setInCorrectQuestionCount(dto.getInCorrectQuestionCount());
        studentHasAssignmentRepository.save(selectedStudentHasAssignment.get());

        changeMarksType(studentHasAssignmentId,dto.getMarksType());
        changeStatus(studentHasAssignmentId);
    }

    @Override
    public ResponseStudentHasAssignmentDTO findByStudentAndAssignmentIds(String studentId, String assignmentId) {
        if (studentId.isEmpty()) throw new EntryNotFoundException("Student id not found");
        if (assignmentId.isEmpty()) throw new EntryNotFoundException("Assignment id not found");

        Optional<StudentHasAssignmentStatusTracker> selectedTrackerStudentAssignment
                = studentHasAssignmentStatusTrackerRepository.findByStudentAssignmentIdStudentIdAndStudentAssignmentIdAssignmentId(studentId, assignmentId);

        Optional<StudentHasAssignment> selectedStudentAssignment
                = studentHasAssignmentRepository.findFirstByStudentPropertyIdAndAssignmentPropertyIdOrderByCreatedAtDesc(studentId, assignmentId);

        if (selectedStudentAssignment.isEmpty())
            return null;

        return ResponseStudentHasAssignmentDTO.builder()
                .propertyId(selectedStudentAssignment.get().getPropertyId())
                .marksType(selectedStudentAssignment.get().getMarksType())
                .fullMarks(selectedStudentAssignment.get().getFullMarks())
                .correctQuestionCount(selectedStudentAssignment.get().getCorrectQuestionCount())
                .inCorrectQuestionCount(selectedStudentAssignment.get().getInCorrectQuestionCount())
                .displayStatus(
                        selectedTrackerStudentAssignment.get().getIsRepeatedAccepted() ? StudentHasAssignmentTypes.REPEAT_START : selectedStudentAssignment.get().getStatusType()
                )
                .build();

    }

    private void changeStatus(String studentHasAssignmentId) {
        if (studentHasAssignmentId.isEmpty()) throw new EntryNotFoundException("Student has assignment id not found");

        Optional<StudentHasAssignment> selectedStudentHasAssignment = studentHasAssignmentRepository.findById(studentHasAssignmentId);
        if (selectedStudentHasAssignment.isEmpty())
            throw new EntryNotFoundException("Student has assignment data not found and please check your student has assignment id");


        selectedStudentHasAssignment.get().setStatusType(StudentHasAssignmentTypes.COMPLETED);
        studentHasAssignmentRepository.save(selectedStudentHasAssignment.get());
    }

    private void changeMarksType(String studentHasAssignmentId, StudentHasAssignmentMarksTypes marksType) {
        if (studentHasAssignmentId.isEmpty()) throw new EntryNotFoundException("Student has assignment id not found");

        Optional<StudentHasAssignment> selectedStudentHasAssignment = studentHasAssignmentRepository.findById(studentHasAssignmentId);
        if (selectedStudentHasAssignment.isEmpty())
            throw new EntryNotFoundException("Student has assignment data not found and please check your student has assignment id");


        selectedStudentHasAssignment.get().setMarksType(marksType);
        studentHasAssignmentRepository.save(selectedStudentHasAssignment.get());
    }
}
