package com.priyanshu4061.BookyourAppointment.AppiDoct.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Guardian {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long guardianId;
    private String gender;
    private String phone;
    private String name;
    private String address;
    private String aadhaarNumber;
    private Integer totalBooking = 0;


    @ManyToOne
    @JoinColumn(name = "user_Id", nullable = false )
    private User user;

    @OneToMany(mappedBy = "guardian", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Patient> patients = new ArrayList<>();

    public Long getGuardianId() {return guardianId;}
    public void setGuardianId(Long guardianId) {this.guardianId = guardianId;}

    public Integer getTotalBooking() {return totalBooking;}
    public void setTotalBooking(Integer totalBooking) {this.totalBooking = totalBooking;}


    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}

    public String getAddress() {return address;}
    public void setAddress(String address) {this.address = address;}

    public String getGender() {return gender;}
    public void setGender(String gender) {this.gender = gender;}

    public String getAadhaarNumber() {return aadhaarNumber;}
    public void setAadhaarNumber(String aadhaarNumber) {this.aadhaarNumber = aadhaarNumber;}

    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public List<Patient> getPatients() {return patients;}
    public void setPatients(List<Patient> patients) {this.patients = patients;}
}
