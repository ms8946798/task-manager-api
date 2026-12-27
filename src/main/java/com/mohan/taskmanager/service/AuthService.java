package com.mohan.taskmanager.service;

import com.mohan.taskmanager.dto.AuthRequest;
import com.mohan.taskmanager.dto.AuthResponse;
import com.mohan.taskmanager.model.User;
import com.mohan.taskmanager.repository.UserRepository;
import com.mohan.taskmanager.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthService(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
        this.users = users;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public AuthResponse register(AuthRequest req) {
        if (users.existsByUsername(req.username()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already taken");
        users.save(new User(req.username(), encoder.encode(req.password())));
        return new AuthResponse(jwt.generate(req.username()));
    }

    public AuthResponse login(AuthRequest req) {
        User user = users.findByUsername(req.username())
                .filter(u -> encoder.matches(req.password(), u.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong username or password"));
        return new AuthResponse(jwt.generate(user.getUsername()));
    }
}
