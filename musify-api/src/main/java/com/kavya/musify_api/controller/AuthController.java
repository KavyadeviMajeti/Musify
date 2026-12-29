package com.kavya.musify_api.controller;

import com.kavya.musify_api.document.User;
import com.kavya.musify_api.dto.AuthRequest;
import com.kavya.musify_api.dto.AuthResponse;
import com.kavya.musify_api.dto.RegisterRequest;
import com.kavya.musify_api.dto.UserResponse;
import com.kavya.musify_api.service.AppDetailsService;
import com.kavya.musify_api.service.UserService;
import com.kavya.musify_api.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final  AuthenticationManager authenticationManager;
    private final AppDetailsService appDetailsService;
    private  final JwtUtil jwtUtil;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
         try{
             UserResponse response=userService.register(request);
             return ResponseEntity.ok(response);
         }
         catch(RuntimeException e){
             return  ResponseEntity.badRequest().body(e.getMessage());
         }
         catch(Exception e){
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
         }

    }

    @GetMapping("/login")
    //withotu Jwt token also can validate the authentication request
    public ResponseEntity<?> login(@RequestBody AuthRequest request){

        try{
            //authenticate the user
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));

            //Load user details
            UserDetails userDetails=appDetailsService.loadUserByUsername(request.getEmail());
            User existingUser=userService.findByEmail(request.getEmail());

            //generate the Jwt token
            String token=jwtUtil.generateToken(userDetails,existingUser.getRole().name());//getRole() returns type Role ,name() returns String

            return ResponseEntity.ok(new AuthResponse(token ,request.getEmail(),existingUser.getRole().name()));

        }
        catch(BadCredentialsException e){
            return ResponseEntity.badRequest().body("Email/Password is Incorrect");
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }


    }



}
