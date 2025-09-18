package com.priyanshu4061.BookyourAppointment.AppiDoct.repository;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctor_DoctorId(Long doctorId);

    boolean existsByGuardian_GuardianId(Long guardianId);

    List<Appointment> findByGuardian_GuardianId(Long guardianId);

    //List<Appointment> findByAppointment_AppointmentId(Long clinicId);
}
