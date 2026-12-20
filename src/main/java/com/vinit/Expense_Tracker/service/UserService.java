package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.dto.SignInRequest;
import com.vinit.Expense_Tracker.dto.SignInResponse;
import com.vinit.Expense_Tracker.dto.SignUpRequest;
import com.vinit.Expense_Tracker.exception.InvalidCredentialsException;
import com.vinit.Expense_Tracker.exception.UserAlreadyExistsException;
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
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public List<User> getAllUsers()
    {
        return userRepo.findAll();
    }

    public User signUp(SignUpRequest signUpRequest)
    {
        if(userRepo.existsByUserName(signUpRequest.getUserName()))
        {
            throw new UserAlreadyExistsException("User already exists with this email or username!");
        }

        if(userRepo.existsByEmail(signUpRequest.getEmail()))
        {
            throw new UserAlreadyExistsException("User already exists with this email or username!");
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
                .orElseThrow(()-> new InvalidCredentialsException("Invalid username/email or password"));

        if(!passwordEncoder.matches(signInRequest.getPassword(), user.getPassword()))
        {
            throw new InvalidCredentialsException("Invalid username/email or password");
        }

        String token= jwtService.generateToken(user);

        return new SignInResponse("Successfully signed in!", user.getUserName(), user.getEmail(), token);
    }
}