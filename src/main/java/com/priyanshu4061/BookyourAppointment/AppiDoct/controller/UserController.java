package com.priyanshu4061.BookyourAppointment.AppiDoct.controller;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.AuthRequest;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.AuthResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.UserDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;
import com.priyanshu4061.BookyourAppointment.AppiDoct.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "User REST Api",
        description = "For CURD Operations on Users"
)

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC', 'ROLE_GUARDIAN')")
    @PostMapping("/sign")
    public ResponseEntity<ApiResponse> register(@RequestBody UserDto user){
        return  ResponseEntity.ok(userService.register(user));
    }


    @PostMapping("/logIn")
    public ResponseEntity<AuthResponse> logIn(@RequestBody AuthRequest request){
        return ResponseEntity.ok(userService.logIn(request));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC', 'ROLE_GUARDIAN')")
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse> updateUser(@PathVariable Long userId, @RequestBody UserDto userDto){
        return ResponseEntity.ok(userService.updateUser(userId, userDto));
    }

    //@PreAuthorize("hasAuthority('ROLE_ADMIN)")
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.deleteUser(userId));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC', 'ROLE_GUARDIAN')")
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable Long userId){
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    //@PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

}
