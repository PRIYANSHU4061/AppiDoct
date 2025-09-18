package com.priyanshu4061.BookyourAppointment.AppiDoct.mapper;

import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.ClinicDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Clinic;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;

public class ClinicMapper {

    public static ClinicDto toDto(Clinic clinic) {
        ClinicDto clinicDto = new ClinicDto();
        clinicDto.setClinicId(clinic.getClinicId());
        clinicDto.setClinicAddress(clinic.getClinicAddress());
        clinicDto.setClinicName(clinic.getClinicName());
        clinicDto.setClinicPhone(clinic.getClinicPhone());
        clinicDto.setOwnerName(clinic.getOwnerName());
        clinicDto.setEmail(clinic.getUser().getEmail());
        clinicDto.setUserId(clinic.getUser().getUserId());
        return clinicDto;
    }

    // Updated to accept User as argument
    public static Clinic toEntity(ClinicDto clinicDto, User user) {
        Clinic clinic = new Clinic();
        clinic.setClinicName(clinicDto.getClinicName());
        clinic.setClinicAddress(clinicDto.getClinicAddress());
        clinic.setClinicPhone(clinicDto.getClinicPhone());
        clinic.setOwnerName(clinicDto.getOwnerName());
        clinic.setUser(user);          // ✅ Set User entity properly
        return clinic;
    }
}

