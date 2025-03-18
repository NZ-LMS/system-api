package com.nozomi.system_api.dto.request;

import lombok.*;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RequestApplicationUserPasswordResetDTO {
    private String email;
    private String code;
    private String password;
}
