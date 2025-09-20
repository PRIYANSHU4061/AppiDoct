package com.priyanshu4061.BookyourAppointment.AppiDoct.dto;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Clinic;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Doctor;
import lombok.Data;

import java.util.List;

@Data
public class ClinicDto {
    private Long clinicId;
    private String clinicName;
    private String ownerName;
    private String email;
    private String clinicPhone;
    private String clinicAddress;
    private Long userId;

    public ClinicDto() {}

    public ClinicDto(Long clinicId, String clinicName, String ownerName, String email, String clinicPhone, String clinicAddress, Long userId, Long doctorId) {
        this.clinicId = clinicId;
        this.clinicName = clinicName;
        this.ownerName = ownerName;
        this.email = email;
        this.clinicPhone = clinicPhone;
        this.clinicAddress = clinicAddress;
        this.userId = userId;
    }

    public Long getClinicId() {return clinicId;}
    public void setClinicId(Long clinicId) {this.clinicId = clinicId;}

    public String getClinicName() {return clinicName;}
    public void setClinicName(String clinicName) {this.clinicName = clinicName;}

    public String getOwnerName() {return ownerName;}
    public void setOwnerName(String ownerName) {this.ownerName = ownerName;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getClinicPhone() {return clinicPhone;}
    public void setClinicPhone(String clinicPhone) {this.clinicPhone = clinicPhone;}

    public String getClinicAddress() {return clinicAddress;}
    public void setClinicAddress(String clinicAddress) {this.clinicAddress = clinicAddress;}

    public Long getUserId() {return userId;}
    public void setUserId(Long userId) {this.userId = userId;}

}
