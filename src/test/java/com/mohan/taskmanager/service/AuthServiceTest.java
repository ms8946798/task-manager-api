package com.mohan.taskmanager.service;

import com.mohan.taskmanager.dto.AuthRequest;
import com.mohan.taskmanager.model.User;
import com.mohan.taskmanager.repository.UserRepository;
import com.mohan.taskmanager.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {
    final UserRepository users = mock(UserRepository.class);
    final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    final JwtService jwt = new JwtService("test-secret-that-is-at-least-32-characters", 60000);
    final AuthService service = new AuthService(users, encoder, jwt);

    @Test void loginReturnsValidToken() {
        when(users.findByUsername("mohan")).thenReturn(Optional.of(new User("mohan", encoder.encode("secret1"))));
        String token = service.login(new AuthRequest("mohan", "secret1")).token();
        assertEquals("mohan", jwt.extractUsername(token));
    }

    @Test void loginRejectsWrongPassword() {
        when(users.findByUsername("mohan")).thenReturn(Optional.of(new User("mohan", encoder.encode("secret1"))));
        assertThrows(ResponseStatusException.class, () -> service.login(new AuthRequest("mohan", "nope12")));
    }

    @Test void registerRejectsTakenUsername() {
        when(users.existsByUsername("mohan")).thenReturn(true);
        assertThrows(ResponseStatusException.class, () -> service.register(new AuthRequest("mohan", "secret1")));
    }
}
