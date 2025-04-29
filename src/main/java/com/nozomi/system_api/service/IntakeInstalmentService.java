package com.nozomi.system_api.service;


import com.nozomi.system_api.dto.request.RequestIntakeInstalmentDTO;
import com.nozomi.system_api.dto.response.ResponseIntakeInstallmentDTO;

import java.util.List;

public interface IntakeInstalmentService {

    void create (RequestIntakeInstalmentDTO requestIntakeInstalmentDTO);
    void update (RequestIntakeInstalmentDTO requestIntakeInstalmentDTO, String installmentId);
    void delete (String installmentId);
    void changeStatus(String installmentId);


    List<ResponseIntakeInstallmentDTO> findInstallmentsByIntake(String intakeId);
    ResponseIntakeInstallmentDTO findInstallmentById(String installmentId);
}

