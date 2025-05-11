package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.StudentHasAssignment;
import com.nozomi.system_api.entity.enums.StudentHasAssignmentTypes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentHasAssignmentRepository extends JpaRepository<StudentHasAssignment,String> {
    Optional<StudentHasAssignment> findFirstByStudentPropertyIdAndAssignmentPropertyIdOrderByCreatedAtDesc(String studentId, String assignmentId);

    Page<StudentHasAssignment> findAllByStudentPropertyIdAndStatusTypeOrderByUpdateAtDesc(String studentId, StudentHasAssignmentTypes type, Pageable pageable);
}
