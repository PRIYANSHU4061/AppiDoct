package com.priyanshu4061.BookyourAppointment.AppiDoct.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Clinic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clinicId;
    private String clinicName;
    private String ownerName;
    private String clinicAddress;
    @Column(unique = true, nullable = false)
    private String clinicPhone;

    @OneToMany(mappedBy = "clinic" , cascade = CascadeType.ALL)
    private List<Doctor>  doctorList;

    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;

    public Clinic() {
    }

    public Clinic(Long clinicId, String clinicName, String ownerName, String clinicAddress, String clinicPhone, User user) {
        this.clinicId = clinicId;
        this.clinicName = clinicName;
        this.ownerName = ownerName;
        this.clinicAddress = clinicAddress;
        this.clinicPhone = clinicPhone;
        this.user = user;
    }

    public Long getClinicId() {return clinicId;}
    public void setClinicId(Long clinicId) {this.clinicId = clinicId;}

    public String getClinicName() {return clinicName;}
    public void setClinicName(String clinicName) {this.clinicName = clinicName;}

    public String getOwnerName() {return ownerName;}
    public void setOwnerName(String ownerName) {this.ownerName = ownerName;}

    public String getClinicAddress() {return clinicAddress;}
    public void setClinicAddress(String clinicAddress) {this.clinicAddress = clinicAddress;}

    public String getClinicPhone() {return clinicPhone;}
    public void setClinicPhone(String clinicPhone) {this.clinicPhone = clinicPhone;}

    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}

}
