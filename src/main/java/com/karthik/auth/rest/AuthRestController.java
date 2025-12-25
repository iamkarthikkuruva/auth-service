package com.karthik.auth.rest;

import com.karthik.auth.entity.User;
import com.karthik.auth.payload.SigninRequest;
import com.karthik.auth.payload.SigninResponse;
import com.karthik.auth.payload.SignupRequest;
import com.karthik.auth.payload.SignupResponse;
import com.karthik.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthRestController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signin")
    public ResponseEntity<SigninResponse> authenticate(@RequestBody SigninRequest request) {
        SigninResponse signinResponse = authService.authenticate(request);
        return ResponseEntity.ok(signinResponse);
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> register(@RequestBody SignupRequest register) {
        return ResponseEntity.ok(authService.registerUser(register));
    }
}
