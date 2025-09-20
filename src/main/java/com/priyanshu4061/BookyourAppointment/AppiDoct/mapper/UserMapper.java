package com.priyanshu4061.BookyourAppointment.AppiDoct.mapper;

import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.UserDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserMapper {

    public static User toEntity(UserDto userDto){
        User user = new User();
        user.setEmail(userDto.getEmail());
        user.setRole(userDto.getRole());
        user.setPassword(userDto.getPassword());
        user.setEnabled(true);
        return user;
    }

    public static UserDto toDto(User  user){
        UserDto userDto = new UserDto();
        userDto.setEmail(user.getEmail());
        userDto.setRole(user.getRole());
        return userDto;
    }


}
