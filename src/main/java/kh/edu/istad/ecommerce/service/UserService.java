package kh.edu.istad.ecommerce.service;

import kh.edu.istad.ecommerce.dto.UserCreateRequest;
import kh.edu.istad.ecommerce.dto.UserResponse;
import kh.edu.istad.ecommerce.dto.UserUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // Delete user by ID
    // Return type
    // Parameter type
    void deleteById(UUID id);


    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

}
