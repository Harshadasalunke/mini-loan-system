
package com.example.miniloan.controller;

import com.example.miniloan.model.User;
import com.example.miniloan.repository.UserRepository;
import com.example.miniloan.security.JwtUtil;
import com.example.miniloan.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthControllerTest {

    @Mock
    private UserService userService;
    @Mock
    private UserRepository userRepository;
    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthController authController;

    public AuthControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegister() {
        User user = new User();
        user.setUsername("john");
        user.setPassword("pass");

        when(userRepository.findByUsername("john")).thenReturn(Optional.empty());
        when(userService.register(user)).thenReturn(user);

        ResponseEntity<?> response = authController.register(user);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    void testLoginInvalid() {
        User req = new User();
        req.setUsername("wrong");
        req.setPassword("123");

        when(userRepository.findByUsername("wrong")).thenReturn(Optional.empty());

        ResponseEntity<?> response = authController.login(req);
        assertEquals(401, response.getStatusCodeValue());
    }
}
