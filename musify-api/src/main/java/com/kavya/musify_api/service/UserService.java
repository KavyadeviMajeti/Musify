package com.kavya.musify_api.service;

import com.kavya.musify_api.document.User;
import com.kavya.musify_api.dto.RegisterRequest;
import com.kavya.musify_api.dto.UserResponse;
import com.kavya.musify_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse register(RegisterRequest request){

        if(userRepository.existsById(request.getEmail())){
            throw new RuntimeException("User with this email already exists");
        }
       //create new user
        User newUser=User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.USER)
                .build();
        //saving the user to database
        userRepository.save(newUser);

        //since method returns UserResponse type we build an UserResposne instance
        return UserResponse.builder()
                .id(newUser.getId())
                .email(newUser.getEmail())
                .role(UserResponse.Role.USER)
                .build();


    }

    public User findByEmail(String email){
       return userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User Not Found for the email"+email));
    };



}
