package com.nozomi.system_api.dto.response;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseIntakeDTO {

    private String propertyId;

    private String name;

    private int intakeNumber;

    private LocalDate intakeStartDate;

    private LocalDate intakeEndDate;

    private int availableSeats;

    private boolean activeStatus;

    private BigDecimal price;

    private boolean isInstalmentEnabled;

    private String courseId;

    private String courseName;
}
