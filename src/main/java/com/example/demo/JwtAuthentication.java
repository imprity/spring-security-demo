package com.example.demo;

import com.example.demo.CustomUserDetails;

import java.util.Collection;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.util.Assert;

public class JwtAuthentication implements Authentication, CredentialsContainer {
    private String jwtToken;
    private final CustomUserDetails myUserDetails;
    private boolean authenticated;

    public JwtAuthentication(String jwtToken, CustomUserDetails myUserDetails, boolean authenticated) {

        this.jwtToken = jwtToken;
        this.myUserDetails = myUserDetails;
        this.authenticated = authenticated;

        // we don't need credentials from MyUserDetails
        this.myUserDetails.eraseCredentials();
    }

    @Override
    public String getName() {
        return myUserDetails.getUsername();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return myUserDetails.getAuthorities();
    }

    @Override
    public Object getCredentials() {
        return jwtToken;
    }

    @Override
    public Object getDetails() {
        return null;
    }

    @Override
    public CustomUserDetails getPrincipal() {
        return this.myUserDetails;
    }

    @Override
    public boolean isAuthenticated() {
        return this.authenticated;
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
        Assert.isTrue(
                !isAuthenticated,
                "Cannot set this token to trusted"
                        + " - "
                        + "use constructor which takes a GrantedAuthority list instead");

        this.authenticated = false;
    }

    @Override
    public void eraseCredentials() {
        this.jwtToken = null;
        myUserDetails.eraseCredentials();
    }
}
