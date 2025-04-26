package com.nozomi.system_api.dto.response;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseInstructorIntakeAssignationDTO {

    private String propertyId;
    private String instructorId;
    private String instructorName;
    private String intakeId;
    private String intakeName;
    private String programStatus;
    private int progress;
}
