package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponseProgramStatusDTO;

import java.util.List;


public interface StatusService {

    List<ResponseProgramStatusDTO> getAllProgramStatus();

}
