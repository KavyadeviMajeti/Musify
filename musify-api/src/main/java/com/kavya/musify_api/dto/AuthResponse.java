package com.kavya.musify_api.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AuthResponse {

//    private Boolean success;
//    private String message;
    private String token;
    private String email;
    private String role;

//    public static AuthResponse success(String token,String email,String role){
//        return new AuthResponse(true,"Authentication Successful",token ,email,role);
//    }
//
//    public static AuthResponse error(String message){
//        return new AuthResponse(false,"Authentication Failed",null,null,null);
//    }
}
