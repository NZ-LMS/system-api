package com.nozomi.system_api.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RequestApplicationUserDTO {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String role;
}
