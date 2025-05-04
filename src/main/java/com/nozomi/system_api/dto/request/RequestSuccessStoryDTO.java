package com.nozomi.system_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestSuccessStoryDTO {

    @NotBlank(message = "rating required")
    private int rating;

    @NotBlank(message = "story required")
    private String story;

    @NotBlank(message = "userId required")
    private String userId;

}

