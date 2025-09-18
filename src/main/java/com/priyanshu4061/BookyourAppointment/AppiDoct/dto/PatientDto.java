package com.priyanshu4061.BookyourAppointment.AppiDoct.dto;

import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Gender;

public class PatientDto {
    private Long patientId;
    private String name;
    private Integer age;
    private Gender gender;
    private Long guardianId;

    public PatientDto() {}

    public PatientDto(Long patientId, String name, Integer age, Gender gender, Long guardianId) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.guardianId = guardianId;
    }

    public Long getPatientId() {return patientId;}
    public void setPatientId(Long patientId) {this.patientId = patientId;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public Integer getAge() {return age;}
    public void setAge(Integer age) {this.age = age;}

    public Gender getGender() {return gender;}
    public void setGender(Gender gender) {this.gender = gender;}

    public Long getGuardianId() {return guardianId;}
    public void setGuardianId(Long guardianId) {this.guardianId = guardianId;}
}
