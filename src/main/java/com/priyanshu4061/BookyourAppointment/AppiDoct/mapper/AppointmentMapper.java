package com.priyanshu4061.BookyourAppointment.AppiDoct.mapper;

import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.AppointmentDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.*;

import java.util.List;

public class AppointmentMapper {
    public static AppointmentDto toDto(Appointment appointment) {
        AppointmentDto dto = new AppointmentDto();
        dto.setAppointmentId(appointment.getAppointmentId());
        dto.setDateTime(appointment.getDateTime());
        dto.setReason(appointment.getReason());
        dto.setGuardianName(appointment.getGuardian().getName());
        dto.setPhone(appointment.getGuardian().getPhone());
        dto.setAppointmentStatus(appointment.getAppointmentStatus().name());
        dto.setDoctorName(appointment.getDoctor().getName());

        Patient patient = appointment.getPatient();
        dto.setPatientName(patient.getName());
        dto.setPatientAge(patient.getAge());
        dto.setPatientGender(patient.getGender().name());

        return dto;
    }

    // DTO -> Entity
    public static Appointment toEntity(AppointmentDto dto, Doctor doctor, Guardian guardian, Patient patient) {
        Appointment appointment = new Appointment();
        appointment.setDateTime(dto.getDateTime());
        appointment.setReason(dto.getReason());
        appointment.setAppointmentStatus(AppointmentStatus.BOOKED); // default status
        appointment.setDoctor(doctor);
        appointment.setGuardian(guardian);
        appointment.setPatient(patient);
        return appointment;
    }

    public static List<AppointmentDto> toDtoList(List<Appointment> appointments) {
        return appointments.stream().map(appointment -> {
            AppointmentDto dto = new AppointmentDto();
            dto.setAppointmentId(appointment.getAppointmentId());
            dto.setDateTime(appointment.getDateTime());
            dto.setGuardianName(appointment.getGuardian().getName());
            dto.setPhone(appointment.getGuardian().getPhone());
            dto.setReason(appointment.getReason());
            dto.setAppointmentStatus(appointment.getAppointmentStatus().name());
            dto.setDoctorName(appointment.getDoctor().getName());

            Patient patient = appointment.getPatient();
            dto.setPatientName(patient.getName());
            dto.setPatientAge(patient.getAge());
            dto.setPatientGender(patient.getGender().name());

            return dto;
        }).toList();
    }
}
