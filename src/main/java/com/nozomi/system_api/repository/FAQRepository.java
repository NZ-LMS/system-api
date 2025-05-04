package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.FAQ;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FAQRepository extends JpaRepository<FAQ, String> {

    Page<FAQ> findByQuestionContainingIgnoreCase(String searchText, Pageable pageable);
}
