package com.nozomi.system_api.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseRecordPlayDto {

    private boolean status;
    private String resourceUrl;
}
