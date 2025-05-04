package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestEnrollmentDTO;
import com.nozomi.system_api.dto.response.ResponseStudentCourseEnrollmentEligibilityDTO;
import com.nozomi.system_api.dto.response.paginate.PaginatedEnrollmentDTO;
import com.nozomi.system_api.entity.Enrollment;

import java.util.List;

public interface EnrollmentService {
    void createEnrollment(RequestEnrollmentDTO dto, String studentId, String intakeId);
    PaginatedEnrollmentDTO getAllEnrollments(int page, int size);

    void changeActiveStatus(String enrollmentId);

    ResponseStudentCourseEnrollmentEligibilityDTO checkEnrollmentEligibility(String intakeId, String studentId);

}
