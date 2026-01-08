package com.ggm.platform.controller;

import com.ggm.platform.dto.LoginRequest;
import com.ggm.platform.security.JwtUtil;
import com.ggm.platform.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/auth")

public class AuthRestController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;


    public AuthRestController(AuthService authService,JwtUtil jwtUtil) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public  ResponseEntity<String> login(@RequestBody LoginRequest request){
        boolean authenticated = authService.authenticate(
                request.getUsername(),
                request.getPassword()
        );
        List<String> roles = new ArrayList<String>();
        roles.add("ADMIN");
        if(!authenticated)
            return ResponseEntity.status(401).body("invalid credentials");
            else{
              //  return ResponseEntity.status(200).body("valid");
            String token = jwtUtil.generateToken(request.getUsername(),roles);
        return ResponseEntity.status(200).body(token);
    }



}
}
