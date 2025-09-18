package com.priyanshu4061.BookyourAppointment.AppiDoct.mapper;

import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.PatientDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Gender;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Guardian;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Patient;

import java.util.List;

public class PatientMapper {
    public static Patient toEntity(PatientDto patientDto, Guardian guardian){
        Patient patient = new Patient();
        patient.setName(patientDto.getName());
        patient.setAge(patientDto.getAge());
        patient.setGender(patientDto.getGender());
        patient.setGuardian(guardian);
        return patient;
    }

    public static List<PatientDto> toDtoList(List<Patient> patients) {
        return patients.stream()
                .map(patient -> {
                    PatientDto dto = new PatientDto();
                    dto.setPatientId(patient.getPatientId());
                    dto.setName(patient.getName());
                    dto.setAge(patient.getAge());
                    dto.setGender(Gender.valueOf(patient.getGender().name()));
                    return dto;
                })
                .toList();
    }


    public static PatientDto toDto(Patient patient){
        PatientDto patientDto = new PatientDto();
        patientDto.setName(patient.getName());
        patientDto.setAge(patient.getAge());
        patientDto.setPatientId(patient.getPatientId());

        return patientDto;
    }
}
