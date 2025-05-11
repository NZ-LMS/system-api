package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponseStudentDashboardDetailDTO;
import com.nozomi.system_api.dto.response.ResponseStudentDashboardViewEnrolledCourseDTO;

import java.util.List;

public interface DashboardService {

    List<ResponseStudentDashboardViewEnrolledCourseDTO> getStudentEnrolledCourses(String studentId);
    ResponseStudentDashboardDetailDTO getStudentDashboardDetail(String studentId, String intakeId);

}
