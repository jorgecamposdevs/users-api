package com.ms.user.dtos.records.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRecordRequestDTO(@NotBlank String name, @NotBlank @Email String email) {
}
