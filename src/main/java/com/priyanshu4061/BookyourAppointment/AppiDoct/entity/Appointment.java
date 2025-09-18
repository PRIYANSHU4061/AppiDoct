package com.priyanshu4061.BookyourAppointment.AppiDoct.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;
    private LocalDateTime dateTime;
    public String reason;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus appointmentStatus;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "guardian_id",nullable = false)
    private Guardian guardian;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    public Appointment() {
    }

    public Long getAppointmentId() {return appointmentId;}
    public void setAppointmentId(Long appointmentId) {this.appointmentId = appointmentId;}

    public LocalDateTime getDateTime() {return dateTime;}
    public void setDateTime(LocalDateTime dateTime) {this.dateTime = dateTime;}

    public AppointmentStatus getAppointmentStatus() {return appointmentStatus;}
    public void setAppointmentStatus(AppointmentStatus appointmentStatus) {this.appointmentStatus = appointmentStatus;}

    public Doctor getDoctor() {return doctor;}
    public void setDoctor(Doctor doctor) {this.doctor = doctor;}

    public Guardian getGuardian() {return guardian;}
    public void setGuardian(Guardian guardian) {this.guardian = guardian;}

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }


    public String getReason() {return reason;}
    public void setReason(String reason) {this.reason = reason;}
}
