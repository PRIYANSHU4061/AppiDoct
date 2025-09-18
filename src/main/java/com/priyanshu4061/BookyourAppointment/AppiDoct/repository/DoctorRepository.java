package com.priyanshu4061.BookyourAppointment.AppiDoct.repository;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Clinic;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long > {
    List<Doctor> findByClinic_ClinicId(Long clinicId);
}
