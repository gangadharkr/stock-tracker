package com.project.stocktracker.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthRequest {
    private String usernameOrEmail;   // ✅ single field for login
    private String password;
}
