package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.CourseContentType;
import com.nozomi.system_api.entity.enums.Specialization;
import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseStudentDashboardAssigmentMarksDetailDTO {

    private String assigmentType;
    private Long marks;
//    private ArrayList<Long> marks;
//    private ArrayList<String> name;

}
