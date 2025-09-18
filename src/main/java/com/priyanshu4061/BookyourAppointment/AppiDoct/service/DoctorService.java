package com.priyanshu4061.BookyourAppointment.AppiDoct.service;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.DoctorDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Clinic;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Doctor;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.ClinicNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.DoctorNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.UserNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.DoctorMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.ClinicRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final ClinicRepository clinicRepository;

    public DoctorService(DoctorRepository doctorRepository, ClinicRepository clinicRepository) {
        this.doctorRepository = doctorRepository;
        this.clinicRepository = clinicRepository;
    }


    public ApiResponse addDoctor(DoctorDto doctorDto) {
        if(clinicRepository.findById(doctorDto.getClinicId()).isEmpty()){
            throw new RuntimeException("ClinicId is wrong");
        }
        Clinic clinic = clinicRepository.findById(doctorDto.getClinicId()).orElseThrow(()-> new ClinicNotFoundException("Clinic not found"));
        doctorRepository.save(DoctorMapper.toEntity(doctorDto, clinic));
        return new ApiResponse("Doctor registered Successfully");
    }


    public ApiResponse deleteDoctor(Long doctorId) {
        if(doctorRepository.existsById(doctorId)){
            doctorRepository.deleteById(doctorId);
            return new ApiResponse("Doctor deleted successfully");
        }else {
            throw new DoctorNotFoundException("Doctor doesn't existed by this id : " + doctorId);
        }
    }


    public ApiResponse updateDoctor(Long doctorId, DoctorDto newData) {
        return doctorRepository.findById(doctorId).map(doctor -> {
            if (newData.getName() != null) {
                doctor.setName(newData.getName());
            }

            if (newData.getSpecialization() != null) {
                doctor.setSpecialization(newData.getSpecialization());
            }

            if (newData.getFees() != null) {
                doctor.setFees(newData.getFees());
            }

            if (newData.getTiming() != null) {
                doctor.setTiming(newData.getTiming());
            }
            doctorRepository.save(doctor);
            return new ApiResponse("New Data Uploaded Successfully");
        }).orElseThrow(() -> new DoctorNotFoundException("Doctor doesn't existed by this id : " + doctorId));
    }

    public List<DoctorDto> getAllDoctor() {
        return doctorRepository.findAll().stream().map(DoctorMapper::toDto).toList();
    }


    public DoctorDto getDoctorById(Long doctorId) {
        return DoctorMapper.toDto(doctorRepository.findById(doctorId).orElseThrow(() -> new DoctorNotFoundException("Doctor doesn't existed by this id : " + doctorId)));
    }


    public List<DoctorDto> getAllDoctorsByClinicId(Long clinicId) {
        List<Doctor> doctorList = doctorRepository.findByClinic_ClinicId(clinicId);
        if (doctorList.isEmpty()) {
            throw new UserNotFoundException("No doctors found for clinicId: " + clinicId);
        }
        return DoctorMapper.toDtoList(doctorList);
    }

}
