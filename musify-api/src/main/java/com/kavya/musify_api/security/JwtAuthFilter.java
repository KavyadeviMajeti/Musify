package com.kavya.musify_api.security;


import com.kavya.musify_api.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


//This class is extracting the JWT token from the user subsequent request and validating(ie expiry & signature)
//and saying that user is authenticated to spring security
@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        //incase request lo ivi unte ,just go to ohter filter and stop this remaining validating ,extracting jwtToken this
        //becux these are public routes,anyone can access the routes wihtout any authentication(ie JWT header)
        //
        if(request.getRequestURI().contains("/login")||request.getRequestURI().contains("/register")||request.getRequestURI().contains("/health")){
            filterChain.doFilter(request,response);
            return;
        }


        //1. Extracting the header form the request header
        final String requestTokenHeader=request.getHeader("Authorization");

        String email=null;
        String jwtToken=null;



        //2. if the token is present and has valid starting with "Bearer "
        if(requestTokenHeader!=null && requestTokenHeader.startsWith("Bearer ")){
            jwtToken=requestTokenHeader.substring(7);//Bearer_ ->7 letters have 6 index ,so form 7th index to last index we can access the JWT token
            try{

                //3. extract the EmailAddress form JWT token(ie while jwt token we gave subject as email of user)
                //ie extracting the subject to get user email address
                email= jwtUtil.extractEmail(jwtToken);//returns email

            }
            catch(IllegalArgumentException e){
                throw new RuntimeException("Unable to get JWT token");
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        }


        filterChain.doFilter(request,response);//pass/call next filter
    }




}
