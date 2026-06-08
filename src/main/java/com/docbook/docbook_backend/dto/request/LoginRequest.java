package com.docbook.docbook_backend.dto.request;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}