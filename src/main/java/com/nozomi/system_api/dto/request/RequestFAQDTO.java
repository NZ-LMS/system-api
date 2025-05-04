package com.nozomi.system_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestFAQDTO {

    private String faqId;

    @NotBlank
    private String question;

    @NotBlank
    private String answer;
}