package com.nozomi.system_api.repository;

import com.nozomi.system_api.dto.response.converters.AssignmentMarksStats;
import com.nozomi.system_api.entity.CourseContentType;
import com.nozomi.system_api.entity.Intake;
import com.nozomi.system_api.entity.Student;
import com.nozomi.system_api.entity.StudentHasAssignment;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentMarksTypes;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentTypes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentHasAssignmentRepository extends JpaRepository<StudentHasAssignment,String> {
    Optional<StudentHasAssignment> findFirstByStudentPropertyIdAndAssignmentPropertyIdOrderByCreatedAtDesc(String studentId, String assignmentId);

  
    List<StudentHasAssignment> findStudentHasAssignmentsByAssignment_IntakeAndAssignment_Lesson_CourseStage_CourseContentTypeAndStatusType(Intake assignmentIntake, CourseContentType assignmentLessonCourseStageCourseContentType, StudentHasAssignmentTypes statusType);


    @Query("""
    SELECT 
        MAX(s.fullMarks) AS maxMarks,
        MIN(s.fullMarks) AS minMarks,
        AVG(s.fullMarks) AS averageMarks
    FROM StudentHasAssignment s
    WHERE 
        s.assignment.intake = :intake AND
        s.assignment.lesson.courseStage.courseContentType = :courseContentType AND
        s.statusType = :statusType
    """)
    AssignmentMarksStats getAssignmentMarksStatsByFilters(
            @Param("intake") Intake intake,
            @Param("courseContentType") CourseContentType courseContentType,
            @Param("statusType") StudentHasAssignmentTypes statusType
    );



    Page<StudentHasAssignment> findAllByStudentPropertyIdAndStatusTypeOrderByUpdateAtDesc(String studentId, StudentHasAssignmentTypes type, Pageable pageable);

    long countStudentHasAssignmentsByAssignment_IntakeAndStudentAndStatusTypeAndMarksType(Intake assignmentIntake, Student student, StudentHasAssignmentTypes statusType, StudentHasAssignmentMarksTypes marksType);
}
