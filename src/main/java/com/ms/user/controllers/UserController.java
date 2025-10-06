package com.ms.user.controllers;

import com.ms.user.dtos.records.requests.UserRecordRequestDTO;
import com.ms.user.entities.UserEntity;
import com.ms.user.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/users")
    public ResponseEntity<UserEntity> saveUser(@RequestBody @Valid UserRecordRequestDTO userRecordRequestDTO) {
        return new ResponseEntity<>(userService.saveUser(userRecordRequestDTO), HttpStatus.CREATED);
    }
}
