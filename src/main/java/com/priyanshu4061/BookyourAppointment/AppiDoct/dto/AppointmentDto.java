package com.priyanshu4061.BookyourAppointment.AppiDoct.dto;

import java.time.LocalDateTime;

public class AppointmentDto {

    private Long appointmentId;
    private LocalDateTime dateTime;
    private String reason;
    private String appointmentStatus;
    private String doctorName;
    private String phone;
    private String guardianName;
    private String patientName;
    private Integer patientAge;
    private String patientGender;

    public AppointmentDto() {}

    public AppointmentDto(Long appointmentId, LocalDateTime dateTime, String reason, String appointmentStatus, String doctorName, String phone, String guardianName, String patientName, Integer patientAge, String patientGender) {
        this.appointmentId = appointmentId;
        this.dateTime = dateTime;
        this.reason = reason;
        this.appointmentStatus = appointmentStatus;
        this.doctorName = doctorName;
        this.phone = phone;
        this.guardianName = guardianName;
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.patientGender = patientGender;
    }

    // Getters and setters
    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getAppointmentStatus() { return appointmentStatus; }
    public void setAppointmentStatus(String appointmentStatus) { this.appointmentStatus = appointmentStatus; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getGuardianName() {return guardianName;}
    public void setGuardianName(String guardianName) {this.guardianName = guardianName;}

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public Integer getPatientAge() { return patientAge; }
    public void setPatientAge(Integer patientAge) { this.patientAge = patientAge; }

    public String getPatientGender() { return patientGender; }
    public void setPatientGender(String patientGender) { this.patientGender = patientGender; }

    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}

}
