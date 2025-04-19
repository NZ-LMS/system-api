package com.nozomi.system_api.dto.response;

import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseApplicationUserRole {
    private String propertyId;
    private String role;
}
