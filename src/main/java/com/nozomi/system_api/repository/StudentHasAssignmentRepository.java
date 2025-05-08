package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.StudentHasAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentHasAssignmentRepository extends JpaRepository<StudentHasAssignment,String> {
    Optional<StudentHasAssignment> findFirstByStudentPropertyIdAndAssignmentPropertyIdOrderByCreatedAtDesc(String studentId, String assignmentId);
}
