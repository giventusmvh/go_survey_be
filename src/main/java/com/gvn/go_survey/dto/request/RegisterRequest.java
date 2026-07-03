package com.gvn.go_survey.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Username wajib diisi")
        @Size(min = 4, max = 50, message = "Username minimal 4 karakter")
        String username,

        @NotBlank(message = "Password wajib diisi")
        @Size(min = 8, message = "Password minimal 8 karakter")
        String password,

        @NotBlank(message = "Nama wajib diisi")
        String nama) {
}
