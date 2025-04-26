package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.enums.ProgramStatus;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestInstructorIntakeAssignationDTO {

    private String instructorId;
    private String intakeId;
    private ProgramStatus programStatus;

}
