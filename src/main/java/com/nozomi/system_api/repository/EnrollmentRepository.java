package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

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

}
