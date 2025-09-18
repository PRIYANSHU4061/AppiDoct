package com.priyanshu4061.BookyourAppointment.AppiDoct.dto;

public class DoctorDto {
    private Long doctorId;
    private String name;
    private String specialization;
    private Double fees;
    private String timing;
    private Long clinicId;

    public DoctorDto(Long doctorId, String name, String specialization, Double fees, String timing, Long clinicId) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.fees = fees;
        this.timing = timing;
        this.clinicId = clinicId;
    }

    public DoctorDto() {}

    public Long getDoctorId() {return doctorId;}
    public void setDoctorId(Long doctorId) {this.doctorId = doctorId;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getSpecialization() {return specialization;}
    public void setSpecialization(String specialization) {this.specialization = specialization;}

    public Double getFees() {return fees;}
    public void setFees(Double fees) {this.fees = fees;}

    public String getTiming() {return timing;}
    public void setTiming(String timing) {this.timing = timing;}

    public Long getClinicId() {return clinicId;}
    public void setClinicId(Long clinicId) {this.clinicId = clinicId;}
}
