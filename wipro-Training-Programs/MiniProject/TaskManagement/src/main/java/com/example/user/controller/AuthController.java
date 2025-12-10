package com.example.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.user.entity.*;
import com.example.user.repository.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    @PostMapping("/register")
    public String register(@RequestBody User u) {
        userService.register(u);
        return "Registered!";
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User u) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(u.getUsername(), u.getPassword())
        );

        User dbUser = userService.findByUsername(u.getUsername());

        String token = jwtUtil.generateToken(dbUser.getUsername(), dbUser.getRole());

        return Map.of(
                "username", dbUser.getUsername(),
                "role", dbUser.getRole(),
                "token", token
        );
    }
}