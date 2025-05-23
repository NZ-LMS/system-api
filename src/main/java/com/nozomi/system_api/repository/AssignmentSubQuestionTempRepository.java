package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.AssignmentSubQuestionTemp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssignmentSubQuestionTempRepository extends JpaRepository<AssignmentSubQuestionTemp,String> {
}
