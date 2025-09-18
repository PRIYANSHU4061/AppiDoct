package com.priyanshu4061.BookyourAppointment.AppiDoct.service;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.AppointmentDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.*;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.AppointmentMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final GuardianRepository guardianRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              DoctorRepository doctorRepository,
                              GuardianRepository guardianRepository,
                              PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.guardianRepository = guardianRepository;
        this.patientRepository = patientRepository;
    }

    public ApiResponse bookAppointment(AppointmentDto appointmentDto, Long doctorId, Long guardianId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + doctorId));

        Guardian guardian = guardianRepository.findById(guardianId)
                .orElseThrow(() -> new RuntimeException("Guardian not found with id: " + guardianId));

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Guardian not found with id: " + patientId));

        Appointment appointment = AppointmentMapper.toEntity(appointmentDto, doctor, guardian, patient);

        // Increment totalBooking
        guardian.setTotalBooking(guardian.getTotalBooking() + 1);
        guardianRepository.save(guardian);

        appointmentRepository.save(appointment);
        return new ApiResponse("Appointment booked successfully");
    }

    public List<AppointmentDto> getAppointmentsByClinic(Long clinicId) {
        return appointmentRepository.findAll().stream()
                .filter(a -> a.getDoctor().getClinic().getClinicId().equals(clinicId))
                .map(AppointmentMapper::toDto)
                .toList();
    }

    public List<AppointmentDto> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(AppointmentMapper::toDto)
                .toList();
    }

    public AppointmentDto getAppointmentById(Long appointmentId) {
        return appointmentRepository.findById(appointmentId)
                .map(AppointmentMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public ApiResponse deleteAppointment(Long appointmentId) {
        if (appointmentRepository.existsById(appointmentId)) {
            appointmentRepository.deleteById(appointmentId);
            return new ApiResponse("Appointment deleted successfully");
        } else {
            throw new RuntimeException("Appointment not found");
        }
    }

    public ApiResponse updateAppointment(Long appointmentId, AppointmentDto dto) {
        return appointmentRepository.findById(appointmentId).map(appointment -> {
            appointment.setDateTime(dto.getDateTime());
            appointment.setAppointmentStatus(AppointmentStatus.valueOf(dto.getAppointmentStatus()));
            appointmentRepository.save(appointment);
            return new ApiResponse("Appointment updated successfully");
        }).orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    public List<AppointmentDto> getAllAppointmentByDoctorId(Long doctorId) {
        List<Appointment> appointments = appointmentRepository.findByDoctor_DoctorId(doctorId);
        return AppointmentMapper.toDtoList(appointments);
    }

    public List<AppointmentDto> getAllAppointmentByGuardianId(Long guardianId) {
        List<Appointment> appointments = appointmentRepository.findByGuardian_GuardianId(guardianId);
        return AppointmentMapper.toDtoList(appointments);
    }
}
