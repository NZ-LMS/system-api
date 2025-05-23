package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.enums.Specialization;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseStudentDashboardCourseOverviewDTO {

    private String courseName;
    private String duration;
    private int progress;
    private List<ResponseStudentDashboardViewInstructorDetailDTO> instructors;
    private String instructorAvatar;
    private int assigmentCount;
    private String status;


}
