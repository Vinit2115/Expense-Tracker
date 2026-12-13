package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.dto.SignInRequest;
import com.vinit.Expense_Tracker.dto.SignInResponse;
import com.vinit.Expense_Tracker.dto.SignUpRequest;
import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService
{
    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;

    public List<User> getAllUsers()
    {
        return userRepo.findAll();
    }

    public User signUp(SignUpRequest signUpRequest)
    {
        if(userRepo.existsByUserName(signUpRequest.getUserName()))
        {
            throw new IllegalArgumentException("User already exists!");
        }

        if(userRepo.existsByEmail(signUpRequest.getEmail()))
        {
            throw new IllegalArgumentException("User already exists with "+ signUpRequest.getEmail()+" mail id");
        }

        User user = new User();
        user.setUserName(signUpRequest.getUserName());
        user.setEmail(signUpRequest.getEmail());
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));

        return userRepo.save(user);
    }

    public SignInResponse signIn(SignInRequest signInRequest)
    {
        User user=userRepo.findByUserNameOrEmail(signInRequest.getIdentifier(), signInRequest.getIdentifier())
                .orElseThrow(()-> new IllegalArgumentException("No such user"));

        if(!passwordEncoder.matches(user.getPassword(), signInRequest.getPassword()))
        {
            throw new IllegalArgumentException("Password does not match");
        }

        return new SignInResponse("Successfully signed in!", user.getUserName(), user.getEmail());
    }
}