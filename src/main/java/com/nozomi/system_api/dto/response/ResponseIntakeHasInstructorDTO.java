package com.nozomi.system_api.dto.response;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseIntakeHasInstructorDTO {

    private String instructorId;
    private String instructorName;
    private String email;

}
