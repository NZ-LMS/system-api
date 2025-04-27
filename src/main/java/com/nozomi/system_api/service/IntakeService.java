package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestIntakeDTO;
import com.nozomi.system_api.dto.response.ResponseInstructorDTO;
import com.nozomi.system_api.dto.response.ResponseIntakeDTO;
import com.nozomi.system_api.dto.response.paginate.PaginateIntakeDTO;
import com.nozomi.system_api.dto.response.paginate.PaginateResponseInstructorDTO;
import org.springframework.validation.annotation.Validated;

@Validated
public interface IntakeService {

    void create(RequestIntakeDTO intakeDTO);
    void update(RequestIntakeDTO intakeDTO, String instructorId);
    void delete(String intakeId);
    void changeStatus(String intakeId);
    void changeinstalment(String intakeId);

    ResponseIntakeDTO findById(String intakeId);
    PaginateIntakeDTO findAll(String searchText, int pageNumber, int pageSize);

}
