package com.priyanshu4061.BookyourAppointment.AppiDoct.service;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.GuardianDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.PatientDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Patient;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.GuardianAlreadyExistException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.GuardianNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.UserNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.GuardianMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.PatientMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.AppointmentRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.GuardianRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.PatientRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GuardianService {
    private final GuardianRepository guardianRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;

    public GuardianService(GuardianRepository guardianRepository, UserRepository userRepository, AppointmentRepository appointmentRepository, PatientRepository patientRepository) {
        this.guardianRepository = guardianRepository;
        this.userRepository = userRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public ApiResponse addGuardian(GuardianDto guardianDto){
        User user = userRepository.findById(guardianDto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + guardianDto.getUserId()));

        if(guardianRepository.existsByAadhaarNumber(guardianDto.getAadhaarNumber())){
            throw new GuardianAlreadyExistException("Guardian already Exist with this AadhaarNumber : " + guardianDto.getAadhaarNumber());
        }

        guardianRepository.save(GuardianMapper.toEntity(guardianDto, user));
        return new ApiResponse("Guardian Added Successfully");
    }

    public List<GuardianDto> getAllGuardian(){
        return guardianRepository
                .findAll()
                .stream()
                .map(GuardianMapper::toDto)
                .toList();
    }

    public ApiResponse deleteGuardian(Long guardianId){
        if (appointmentRepository.existsByGuardian_GuardianId(guardianId)) {
            throw new RuntimeException("Cannot delete guardian with existing appointments");
        }
        if(guardianRepository.existsById(guardianId)){
            guardianRepository.deleteById(guardianId);
            return new ApiResponse("Guardian deleted Successfully");
        }else {
            throw new GuardianNotFoundException("Guardian not found with this guardianId: " + guardianId);
        }
    }

    public ApiResponse updateGuardian(Long guardianId, GuardianDto newData) {
        return guardianRepository.findById(guardianId).map(guardian -> {

            if (newData.getGender() != null) {
                guardian.setGender(newData.getGender());
            }

            if (newData.getAddress() != null) {
                guardian.setAddress(newData.getAddress());
            }

            if (newData.getPhone() != null) {
                guardian.setPhone(newData.getPhone());
            }

            if (newData.getAadhaarNumber() != null) {
                guardian.setAadhaarNumber(newData.getAadhaarNumber());
            }

            if (newData.getName() != null) {
                guardian.setName(newData.getName());
            }
            guardianRepository.save(guardian);
            return new ApiResponse("New Data Uploaded Successfully");
        }).orElseThrow(() -> new GuardianNotFoundException("Guardian not found with this guardianId: " + guardianId));
    }


    public GuardianDto getGuardianById(Long guardianId) {
        return GuardianMapper.toDto(guardianRepository.findById(guardianId).orElseThrow(() -> new GuardianNotFoundException("Guardian not found with this guardianId: " + guardianId)));
    }

}
