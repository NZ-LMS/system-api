package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.Enrollment;
import com.nozomi.system_api.entity.Intake;
import com.nozomi.system_api.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment,String> {

    @Query(value = "SELECT COUNT(property_id) FROM enrollment",nativeQuery = true)
    Long findAllCount();


    List<Enrollment> findAllByStudent_PropertyId(String studentPropertyId);

    List<Enrollment> findAllByStudentPropertyIdAndCoursePropertyId(String studentId, String courseId);
    List<Enrollment> findAllByStudentPropertyId(String studentId);

    List<Enrollment> findAllByStudentPropertyIdAndCourseNameContainingIgnoreCase(String studentId, String searchText);

    default List<Enrollment> findByStudentAndOptionalCourse(String studentId, String courseId) {
        if (courseId != null && !courseId.isEmpty()) {
            return findAllByStudentPropertyIdAndCoursePropertyId(studentId, courseId);
        } else {
            return findAllByStudentPropertyId(studentId);
        }
    }

    @Query(
            "SELECT e FROM Enrollment e WHERE e.student.propertyId = :studentId AND e.intake.propertyId = :intakeId"
    )
    Optional<Enrollment> getEnrollmentByStudentAndIntake(String studentId, String intakeId);

    Optional<Enrollment> findByStudentPropertyIdAndCoursePropertyId(String studentId, String courseId);

}
