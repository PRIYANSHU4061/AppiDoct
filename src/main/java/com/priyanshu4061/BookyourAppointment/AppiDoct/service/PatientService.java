package com.priyanshu4061.BookyourAppointment.AppiDoct.service;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.PatientDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Guardian;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Patient;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.UserNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.PatientMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.GuardianRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final GuardianRepository guardianRepository;

    public PatientService(PatientRepository patientRepository, GuardianRepository guardianRepository) {
        this.patientRepository = patientRepository;
        this.guardianRepository = guardianRepository;
    }

    // This all for Admin
    public PatientDto addPatient(PatientDto patientDto){
        Guardian guardian = guardianRepository.findById(patientDto.getGuardianId())
                .orElseThrow(() -> new UserNotFoundException("Guardian not found"));

        Patient savedPatient = patientRepository.save(PatientMapper.toEntity(patientDto, guardian));

        return PatientMapper.toDto(savedPatient);
    }

    public ApiResponse updatePatient(Long patientId, PatientDto newData){
        return patientRepository.findById(patientId).map(patient -> {
            patient.setName(newData.getName());
            patient.setGender(newData.getGender());
            patient.setAge(newData.getAge());
            patientRepository.save(patient);
            return new ApiResponse("Patient Update Successfully");
        }).orElseThrow(()-> new UserNotFoundException("Patient Not found with this PatientID : " + patientId ));
    }

    public List<Patient> getAllPatient(){
        return patientRepository.findAll();
    }

    public PatientDto getPatientById(Long patientId){
        return PatientMapper.toDto(patientRepository.findById(patientId).orElseThrow(()-> new UserNotFoundException("Patient doesn't exist with this patientId")));
    }

    public ApiResponse deletePatient(Long patientId){
        patientRepository.deleteById(patientId);
        return new ApiResponse("Patient deleted Successfully");
    }

    //It is for Guardian
    public List<PatientDto> getAllPatientWithGuardianId(Long guardianId) {
        List<Patient> patientList = patientRepository.findByGuardian_GuardianId(guardianId);
        return PatientMapper.toDtoList(patientList);  // Empty list if no patient yet
    }
}
