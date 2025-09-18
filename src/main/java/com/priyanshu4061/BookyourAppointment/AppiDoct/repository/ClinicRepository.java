package com.priyanshu4061.BookyourAppointment.AppiDoct.repository;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Clinic;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClinicRepository  extends JpaRepository<Clinic, Long> {
    boolean existsByUser(User user);
    boolean existsByClinicPhone(String clinicPhone);
}
