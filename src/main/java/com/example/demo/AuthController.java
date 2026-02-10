package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final MemberRepository memberRepository;
    private final AuthenticationManager authManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/auth/signup")
    public void signup(@RequestBody SignupRequest req) {
        Member member = new Member(
                req.getEmail(), passwordEncoder.encode(req.getPassword()), req.getRole());
        memberRepository.save(member);
    }

    @PostMapping("/auth/login")
    public TokenResponse login(@RequestBody LoginRequest req) {
        Authentication auth =
                authManager.authenticate(
                        UsernamePasswordAuthenticationToken.unauthenticated(
                                req.getEmail(), req.getPassword()));

        // TODO: handle the case where principal is not CustomUserDetails
        CustomUserDetails details = (CustomUserDetails) auth.getPrincipal();

        String token = jwtUtil.generateToken(details.getEmail(), details.getRole());

        return new TokenResponse(token);
    }
}