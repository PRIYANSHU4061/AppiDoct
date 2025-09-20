package com.priyanshu4061.BookyourAppointment.AppiDoct.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;
    private String name;
    private Integer age;
    private Gender gender;


    @ManyToOne
    @JoinColumn(name = "guardian_id" , nullable = false)
    private Guardian guardian;

    @OneToMany(mappedBy = "patient" , cascade = CascadeType.ALL)
    private List<Appointment> appointments;

    public Long getPatientId() {return patientId;}
    public void setPatientId(Long patientId) {this.patientId = patientId;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public Integer getAge() {return age;}
    public void setAge(Integer age) {this.age = age;}

    public Gender getGender() {return gender;}
    public void setGender(Gender gender) {this.gender = gender;}

    public Guardian getGuardian() {return guardian;}
    public void setGuardian(Guardian guardian) {this.guardian = guardian;}
}
