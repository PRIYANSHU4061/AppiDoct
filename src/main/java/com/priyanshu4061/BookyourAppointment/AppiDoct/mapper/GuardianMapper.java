package com.priyanshu4061.BookyourAppointment.AppiDoct.mapper;

import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.GuardianDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Guardian;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;

public class GuardianMapper {
    public static GuardianDto toDto(Guardian guardian){
        GuardianDto guardianDto = new GuardianDto();
        guardianDto.setGuardianId(guardian.getGuardianId());
        guardianDto.setAadhaarNumber(guardian.getAadhaarNumber());
        guardianDto.setGender(guardian.getGender());
        guardianDto.setName(guardian.getName());
        guardianDto.setPhone(guardian.getPhone());
        guardianDto.setAddress(guardian.getAddress());
        guardianDto.setUserId(guardian.getUser().getUserId());
        guardianDto.setTotalBooking(guardian.getTotalBooking());
        return guardianDto;
    }

    public static Guardian toEntity(GuardianDto guardianDto, User user){
        Guardian guardian = new Guardian();
        guardian.setGender(guardianDto.getGender());
        guardian.setName(guardianDto.getName());
        guardian.setAadhaarNumber(guardianDto.getAadhaarNumber());
        guardian.setPhone(guardianDto.getPhone());
        guardian.setAddress(guardianDto.getAddress());
        guardian.setTotalBooking(guardianDto.getTotalBooking());
        guardian.setUser(user);
        return  guardian;
    }
}
