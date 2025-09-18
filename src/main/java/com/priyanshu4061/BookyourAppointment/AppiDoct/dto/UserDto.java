package com.priyanshu4061.BookyourAppointment.AppiDoct.dto;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Role;

public class UserDto {
    private  Long userId;
    private String email;
    private Role role;
    private String password;

    public UserDto(Long userId, String email, Role role,  String password) {
        this.userId = userId;
        this.email = email;
        this.role = role;
        this.password = password;
    }

    public UserDto() {}

    public Long getUserId() {return userId;}
    public void setUserId(Long userId) {this.userId = userId;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public Role getRole() {return role;}
    public void setRole(Role role) {this.role = role;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

}
