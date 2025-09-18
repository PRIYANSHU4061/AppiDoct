package com.priyanshu4061.BookyourAppointment.AppiDoct.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;
    private String name;
    private String specialization;
    private Double fees;
    private String timing;

    @ManyToOne()
    @JoinColumn(name = "clinic_id", nullable = false)
    private Clinic clinic;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Appointment> appointments = new HashSet<>();


    public Doctor() {}

    public Doctor(Long doctorId, String name, String specialization, Double fees, Clinic clinic, String timing) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.fees = fees;
        this.clinic = clinic;
        this.timing = timing;
    }

    public Long getDoctorId() {return doctorId;}
    public void setDoctorId(Long doctorId) {this.doctorId = doctorId;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getSpecialization() {return specialization;}
    public void setSpecialization(String specialization) {this.specialization = specialization;}

    public Double getFees() {return fees;}
    public void setFees(Double fees) {this.fees = fees;}

    public Clinic getClinic() {return clinic;}
    public void setClinic(Clinic clinic) {this.clinic = clinic;}

    public String getTiming() {return timing;}
    public void setTiming(String timing) {this.timing = timing;}

    public Set<Appointment> getAppointments() {return appointments;}
    public void setAppointments(Set<Appointment> appointments) {this.appointments = appointments;}
}
