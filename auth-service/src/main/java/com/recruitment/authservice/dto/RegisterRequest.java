package com.recruitment.authservice.dto;

// role must be "CANDIDATE" or "RECRUITER"
public record RegisterRequest(String username, String password, String role) {
}
