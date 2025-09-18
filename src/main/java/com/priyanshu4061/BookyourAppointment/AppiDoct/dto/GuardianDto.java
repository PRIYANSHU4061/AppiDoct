package com.priyanshu4061.BookyourAppointment.AppiDoct.dto;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Patient;
import java.util.List;

public class GuardianDto {
    private Long guardianId;
    private String address;
    private String name;
    private String gender;
    private String phone;
    private String aadhaarNumber;
    private Long userId;
    private Integer totalBooking;
    private List<Patient> patient;

    public GuardianDto(Long guardianId, String address, String name, String gender, String phone, String aadhaarNumber, Long userId, Integer totalBooking, List<Patient> patient) {
        this.guardianId = guardianId;
        this.address = address;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.aadhaarNumber = aadhaarNumber;
        this.userId = userId;
        this.totalBooking = totalBooking;
        this.patient = patient;
    }

    public GuardianDto() {}

    public Long getGuardianId() {return guardianId;}
    public void setGuardianId(Long guardianId) {this.guardianId = guardianId;}

    public String getAddress() {return address;}
    public void setAddress(String address) {this.address = address;}

    public String getGender() {return gender;}
    public void setGender(String gender) {this.gender = gender;}

    public String getAadhaarNumber() {return aadhaarNumber;}
    public void setAadhaarNumber(String aadhaarNumber) {this.aadhaarNumber = aadhaarNumber;}

    public Long getUserId() {return userId;}
    public void setUserId(Long userId) {this.userId = userId;}

    public Integer getTotalBooking() {return totalBooking;}
    public void setTotalBooking(Integer totalBooking) {this.totalBooking = totalBooking;}

    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public List<Patient> getPatient() {return patient;}
    public void setPatient(List<Patient> patient) {this.patient = patient;}
}
