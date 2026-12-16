package kh.edu.istad.restfulapi .dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotBlank @Size(max = 50) String username,
        @NotBlank @Size(min=12, max = 1024) String password,
        @NotBlank @Size(max = 50) String fullName
) {
}
