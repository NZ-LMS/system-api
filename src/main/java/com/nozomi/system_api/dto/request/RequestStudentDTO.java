package com.nozomi.system_api.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.nozomi.system_api.entity.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestStudentDTO {

    @NotBlank(message = "User id is required")
    private String userId;

    @NotBlank(message = "Display name is required")
    private String displayName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "DOB is required")
    private LocalDate dob;

    @NotBlank(message = "NIC is required")
    private String nic;

    @NotBlank(message = "Email is required")
    private String email;

    @NotNull(message = "Gender is required")
    private Gender gender;
    
}
