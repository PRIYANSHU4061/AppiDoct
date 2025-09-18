package com.priyanshu4061.BookyourAppointment.AppiDoct.repository;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Guardian;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuardianRepository extends JpaRepository<Guardian, Long> {
    boolean findByPhone(String phone);
    boolean existsByAadhaarNumber(String aadhaarNumber);
}
