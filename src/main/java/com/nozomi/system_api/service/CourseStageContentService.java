package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestCourseStageContentDTO;
import com.nozomi.system_api.dto.request.RequestUpdateCourseStageContentDTO;
import com.nozomi.system_api.dto.response.ResponseCourseStageContentDTO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Validated
public interface CourseStageContentService {

    void create(@Valid RequestCourseStageContentDTO courseStageContentDTO);
    void update(@Valid RequestUpdateCourseStageContentDTO courseStageContentDTO, String courseStageId);
    void delete(String courseStageId);
    void changeStatus(String courseStageId);

    List<ResponseCourseStageContentDTO> getById(String courseStageId, int page, int size);

}
