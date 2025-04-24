package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.Intake;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IntakeRepository extends JpaRepository<Intake, String> {

    @Query("SELECT COALESCE(MAX(i.intakeNumber), 0) FROM Intake i WHERE i.course.propertyId = :courseId")
    int getLastIntakeNumber(@Param("courseId") String courseId);


    @Override
    Page<Intake> findAll(Pageable pageable);
}
