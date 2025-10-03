package com.mserv.usuarios.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RegisterRequest
{
    private String email;
    private String password;
    private String confirmPassword;
    private String firstName;
    private String lastName;
}
