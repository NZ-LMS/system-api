package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.Course;
import com.nozomi.system_api.entity.Intake;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IntakeRepository extends JpaRepository<Intake, String> {

    @Query("SELECT COALESCE(MAX(i.intakeNumber), 0) FROM Intake i WHERE i.course.propertyId = :courseId")
    int getLastIntakeNumber(@Param("courseId") String courseId);

//    @Query(
//            "SELECT i FROM Intake i " +
//                    "WHERE LOWER(i.course.propertyId) LIKE LOWER(CONCAT('%', :courseId, '%')) OR " +
//                    "LOWER(i.course.propertyId) LIKE LOWER(CONCAT('%', :courseId, '%'))"
//    )
//    Page<Intake> findAllByCourseId(@Param("courseId") String courseId, Pageable pageable);

    @Query(
            "SELECT i FROM Intake i " +
                    "LEFT JOIN i.instructorIntakeAssignations assignation " +
                    "LEFT JOIN assignation.instructor instructor " +
                    "WHERE LOWER(i.course.propertyId) LIKE LOWER(CONCAT('%', :searchText, '%')) " +
                    "OR LOWER(i.propertyId) LIKE LOWER(CONCAT('%', :searchText, '%')) " +   // <-- added to search Intake ID too
                    "OR LOWER(instructor.propertyId) LIKE LOWER(CONCAT('%', :searchText, '%'))"
    )
    Page<Intake> findAllByCourseIdAndInstructorId(@Param("searchText") String searchText,
                                                  Pageable pageable);

}
