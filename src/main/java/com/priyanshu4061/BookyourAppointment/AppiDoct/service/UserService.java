package com.priyanshu4061.BookyourAppointment.AppiDoct.service;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.UserDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.UserAlreadyExistException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.UserNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.UserMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ================= SIGNUP =================
    public ApiResponse register(UserDto userDto) {
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new UserAlreadyExistException("User already exist with this email : " + userDto.getEmail());
        }
        userRepository.save(UserMapper.toEntity(userDto));
        return new ApiResponse("User Added Successfully");

    }

    // ================= UPDATE USER =================
    public ApiResponse updateUser(Long userId, UserDto newData){
        return userRepository.findById(userId).map(user -> {
            if (newData.getEmail() != null) {
                user.setEmail(newData.getEmail());
            }
            if (newData.getPassword() != null) {
                user.setPassword(newData.getPassword());
            }
            if (newData.getRole() != null) {
                user.setRole(newData.getRole());
            }
            userRepository.save(user);
            return new ApiResponse("User data updated successfully");
        }).orElseThrow(() -> new UserNotFoundException("User not found with userId: " + userId));
    }

    // ================= GET ALL USERS =================
    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    // ================= GET USER BY ID =================
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with userId: " + userId));
    }

    // ================= DELETE USER =================
    public ApiResponse deleteUser(Long userId) {
        if (userRepository.existsById(userId)) {
            userRepository.deleteById(userId);
            return new ApiResponse("User deleted successfully");
        } else {
            throw new UserNotFoundException("User not found with userId: " + userId);
        }
    }

    // ================= GET USER BY EMAIL =================
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }
}
