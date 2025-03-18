package com.nozomi.system_api.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseApplicationUserDTO {
    private String username;
    private String firstName;
    private String lastName;
}
