package com.gym.site.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173"})
public class Login {
    record Loginreq(String email,String password){}

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Loginreq req) {
        if (req.email().equals("test@gmail.com") && req.password().equals("1234")) {
            return ResponseEntity.ok("Login success");
        }
        return ResponseEntity.ok("Invalid email or password");
    }
}
