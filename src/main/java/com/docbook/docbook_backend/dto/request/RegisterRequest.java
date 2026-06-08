package com.docbook.docbook_backend.dto.request;

import com.docbook.docbook_backend.enums.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String phone;
    private Role role;
}