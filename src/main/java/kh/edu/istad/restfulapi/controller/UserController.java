package kh.edu.istad.restfulapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restfulapi.dto.UserCreateRequest;
import kh.edu.istad.restfulapi.dto.UserResponse;
import kh.edu.istad.restfulapi.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PatchMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest
    ){
        return userService.updateById(id, userUpdateRequest);
    }

    @ResponseStatus(HttpStatus.CREATED) // customize response status code
    @PostMapping
    public UserResponse create(
            @Valid
            @RequestBody
            UserCreateRequest userCreateRequest) {
        return userService.create(userCreateRequest);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {

        userService.deleteById(id);
    }


    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }


    @GetMapping("/{id}")
    public UserResponse getById (@PathVariable UUID id){
        return userService.getById(id);

    }

}