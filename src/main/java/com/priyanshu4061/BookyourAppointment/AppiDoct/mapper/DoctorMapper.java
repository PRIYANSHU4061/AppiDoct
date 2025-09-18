package com.priyanshu4061.BookyourAppointment.AppiDoct.mapper;

import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.DoctorDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Clinic;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Doctor;

import java.util.List;

public class DoctorMapper {
    public static Doctor toEntity(DoctorDto doctorDto, Clinic clinic){
        Doctor doctor = new Doctor();
        doctor.setName(doctorDto.getName());
        doctor.setSpecialization(doctorDto.getSpecialization());
        doctor.setFees(doctorDto.getFees());
        doctor.setTiming(doctorDto.getTiming());
        doctor.setClinic(clinic);
        return doctor;
    }

    public static DoctorDto toDto(Doctor doctor){
        DoctorDto doctorDto = new DoctorDto();
        doctorDto.setDoctorId(doctor.getDoctorId());
        doctorDto.setName(doctor.getName());
        doctorDto.setSpecialization(doctor.getSpecialization());
        doctorDto.setFees(doctor.getFees());
        doctorDto.setTiming(doctor.getTiming());
        return doctorDto;
    }

    public static List<DoctorDto> toDtoList(List<Doctor> doctors) {
        return doctors.stream()
                .map(doctor -> {
                    DoctorDto doctorDto = new DoctorDto();
                    doctorDto.setDoctorId(doctor.getDoctorId());
                    doctorDto.setName(doctor.getName());
                    doctorDto.setSpecialization(doctor.getSpecialization());
                    doctorDto.setFees(doctor.getFees());
                    doctorDto.setTiming(doctor.getTiming());
                    doctorDto.setClinicId(doctor.getClinic().getClinicId()); // 🔑 helpful for Android
                    return doctorDto;
                })
                .toList();
    }
}
