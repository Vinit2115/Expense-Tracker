package com.vinit.Expense_Tracker.controller;


import com.vinit.Expense_Tracker.dto.SignInRequest;
import com.vinit.Expense_Tracker.dto.SignInResponse;
import com.vinit.Expense_Tracker.dto.SignUpRequest;
import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController
{
        private final UserService userService;

        @GetMapping
        public List<User> getAllUsers()
        {
            return userService.getAllUsers();
        }

        @PostMapping("/signup")
        public ResponseEntity<String> signUp(@Valid @RequestBody SignUpRequest signUpRequest)
        {
                userService.signUp(signUpRequest);
                return ResponseEntity.ok("User registered successfully");
        }

        @PostMapping("/signin")
        public ResponseEntity<SignInResponse> signIn(@Valid @RequestBody SignInRequest signInRequest)
        {
                SignInResponse signInResponse = userService.signIn(signInRequest);

                ResponseCookie cookie = ResponseCookie.from("access_token", signInResponse.getToken()).
                        httpOnly(true).
                        secure(false).
                        sameSite("Strict").
                        path("/").
                        build();

                return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(signInResponse);
        }
}