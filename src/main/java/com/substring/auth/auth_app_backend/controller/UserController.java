package com.substring.auth.auth_app_backend.controller;

import com.substring.auth.auth_app_backend.dtos.UserDto;
import com.substring.auth.auth_app_backend.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@AllArgsConstructor
public class UserController {

    private final UserService servce;

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {

    return ResponseEntity.status(HttpStatus.CREATED).body(servce.createUser(userDto));
    }

    @GetMapping
    public ResponseEntity<Iterable> getAllUser() {

       return ResponseEntity.ok(servce.getALlUser());

    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {

        return ResponseEntity.ok(servce.getUserByEmail(email));

    }

     @DeleteMapping("/{userId}")
    public void deleteUserById(@PathVariable String userId) {
        servce.deleteUser(userId);
    }


    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUserById(@RequestBody UserDto userDto, @PathVariable String userId) {


       return ResponseEntity.ok(servce.updateUser(userDto,userId));
    }

}
