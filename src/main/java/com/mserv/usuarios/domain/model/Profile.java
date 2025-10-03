package com.mserv.usuarios.domain.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Profile {
    private Long id;
    private String firstName;
    private String lastName;
    private String avatarUrl;
    private User user;
}
