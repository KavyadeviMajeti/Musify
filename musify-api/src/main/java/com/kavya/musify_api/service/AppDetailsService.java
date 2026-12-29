package com.kavya.musify_api.service;

import com.kavya.musify_api.document.User;
import com.kavya.musify_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;


@Service
@RequiredArgsConstructor
public class AppDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User existingUser=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found the email:"+email));

        //we got User object,but implemented method return type is UserDetails so we need to return UserDetails object
        //(ctrl+click on UserDetails) it is an Interface,we cant create object for interface
        //we can create object of any of its implementation class(ctrl+Alt+B) on UserDetails we get its impl classes 1)mutable user 2)  3) User
        //we create User class object and return it ,so it is also type of  UserDetails
        return new org.springframework.security.core.userdetails.User(existingUser.getEmail(), existingUser.getPassword(),getAuthorities(existingUser));


    }


    private Collection<? extends GrantedAuthority> getAuthorities(User existingUser){
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + existingUser.getRole().name()));
    }



}
