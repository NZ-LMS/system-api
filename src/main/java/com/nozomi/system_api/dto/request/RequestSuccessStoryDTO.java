package com.nozomi.system_api.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestSuccessStoryDTO {

    private int rating;

    private String story;

    private String userId;

}

