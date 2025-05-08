package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.GetInTouch;
import com.nozomi.system_api.entity.enums.GetInTouchStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GetInTouchRepository extends JpaRepository<GetInTouch, String> {

    long countByStatus(GetInTouchStatus status);

    Page<GetInTouch> findGetInTouchByStatus(GetInTouchStatus status, Pageable pageable);
}

