package com.re.exercise_05.controller;

import com.re.exercise_05.dto.AuthRequest;
import com.re.exercise_05.dto.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final PasswordEncoder passwordEncoder;
    
    // Sử dụng Map để lưu trữ user trong bộ nhớ (Username -> Encoded Password)
    private final Map<String, String> userDatabase = new HashMap<>();

    @Autowired
    public AuthController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest authRequest) {
        String username = authRequest.getUsername();
        String password = authRequest.getPassword();

        if (userDatabase.containsKey(username)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new AuthResponse("Username đã tồn tại."));
        }

        String encodedPassword = passwordEncoder.encode(password);
        userDatabase.put(username, encodedPassword);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse("Đăng ký thành công."));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        String username = authRequest.getUsername();
        String password = authRequest.getPassword();

        if (!userDatabase.containsKey(username)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse("Sai thông tin đăng nhập."));
        }

        String storedEncodedPassword = userDatabase.get(username);

        if (passwordEncoder.matches(password, storedEncodedPassword)) {
            return ResponseEntity.ok(new AuthResponse("Đăng nhập thành công."));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponse("Sai thông tin đăng nhập."));
        }
    }
}
