package com.kavya.musify_api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserResponse {

    private String id;
    private String email;
//    private String password;
    private Role role;

    public enum Role{
        USER,ADMIN
    }
}
