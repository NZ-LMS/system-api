package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.AssignmentQuestionAnswerTemp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssignmentQuestionAnswerTempRepository extends JpaRepository<AssignmentQuestionAnswerTemp,String> {
}
