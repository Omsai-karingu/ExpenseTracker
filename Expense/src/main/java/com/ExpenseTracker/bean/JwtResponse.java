package com.ExpenseTracker.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class JwtResponse {

    private String token;
    private String email;
    private String name;
    private String message;
    private int status;
    private String type;

    public JwtResponse(String token, String email, String name, String message) {
        this.token = token;
        this.email = email;
        this.name = name;
        this.message = message;
    }

    public JwtResponse(String message, int status, String type) {
        this.message = message;
        this.status = status;
        this.type = type;
    }
}
