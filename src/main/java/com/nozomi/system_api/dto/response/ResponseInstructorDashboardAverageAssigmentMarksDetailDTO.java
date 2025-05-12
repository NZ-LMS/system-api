package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.dto.response.converters.AssignmentMarksStats;
import com.nozomi.system_api.entity.enums.Specialization;
import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseInstructorDashboardAverageAssigmentMarksDetailDTO {

    private String assigmentType;
    private AssignmentMarksStats marks;


}
