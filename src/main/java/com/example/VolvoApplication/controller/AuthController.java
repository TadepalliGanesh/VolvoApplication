//package com.example.VolvoApplication.controller;
//
//import com.example.VolvoApplication.model.AuthRequest;
//import com.example.VolvoApplication.model.AuthResponse;
//import com.example.VolvoApplication.utility.JwtUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.security.authentication.AuthenticationManager;
//
//
//@RestController
//@RequestMapping("/api/auth/")
//public class AuthController {
//    @Autowired
//    private AuthenticationManager authManager;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
//        try {
//            var authentication = authManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
//
//            String token = jwtUtil.generateToken(authRequest.getUsername());
//            return ResponseEntity.ok(new AuthResponse(token));
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//        }
//    }
//}
