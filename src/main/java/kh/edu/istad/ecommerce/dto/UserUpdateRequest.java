package kh.edu.istad.ecommerce.dto;

public record UserUpdateRequest(
        String fullName,
        Boolean isActive
) {
}