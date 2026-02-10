package com.example.demo;

import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails, CredentialsContainer {
    private final String email;
    private String password;
    private final String role;


    public CustomUserDetails(Member member) {
        this.email = member.getEmail();
        this.password = member.getPassword();
        this.role = member.getRole();
    }

    public CustomUserDetails(String email, String password, String role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public String getRole() {
        return this.role;
    }

    public String getEmail() {
        return this.email;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 저도 왠지는 정말 모르겠는데 ROLE_ 요거를 붙여야 합니다.
        // 안그러며는 Spring Security의 hasRole 이 동작하지 않습니다.
        return List.of((GrantedAuthority) ()->"ROLE_" + this.role);
    }


    @Override public String getPassword() { return this.password; }
    @Override public String getUsername() { return this.email; }

    @Override
    public void eraseCredentials() {
        this.password = null;
    }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}
