package com.priyanshu4061.BookyourAppointment.AppiDoct.service;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.ClinicDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Clinic;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.Doctor;
import com.priyanshu4061.BookyourAppointment.AppiDoct.entity.User;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.ClinicAlreadyExistException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.ClinicNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.exception.UserNotFoundException;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.ClinicMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.AppointmentRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.ClinicRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.DoctorRepository;
import com.priyanshu4061.BookyourAppointment.AppiDoct.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClinicService {
    private final ClinicRepository clinicRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;

    public ClinicService(ClinicRepository clinicRepository, UserRepository userRepository, AppointmentRepository appointmentRepository) {
        this.clinicRepository = clinicRepository;
        this.userRepository = userRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public ApiResponse addClinic(ClinicDto clinicDto) {
        if(clinicRepository.existsByClinicPhone(clinicDto.getClinicPhone())){
            throw new ClinicAlreadyExistException("Clinic Already Found with this Phone Number : " + clinicDto.getClinicPhone());
        }
        User user = userRepository.findById(clinicDto.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + clinicDto.getUserId()));

        clinicRepository.save(ClinicMapper.toEntity(clinicDto, user ));
        return new ApiResponse("Clinic Added");
    }

    public ApiResponse deleteClinic(Long clinicId) {
        if(clinicRepository.existsById(clinicId)){
            clinicRepository.deleteById(clinicId);
            return new ApiResponse("Clinic deleted successfully");
        }else {
            throw new ClinicNotFoundException("Clinic doesn't existed by this id : " + clinicId);
        }
    }

    public ApiResponse updateClinic(Long clinicId, ClinicDto newData) {
        return clinicRepository.findById(clinicId).map(clinic -> {
            if (newData.getOwnerName() != null) {
                clinic.setOwnerName(newData.getOwnerName());
            }
            if (newData.getClinicName() != null) {
                clinic.setClinicName(newData.getClinicName());
            }
            if (newData.getClinicPhone() != null) {
                clinic.setClinicPhone(newData.getClinicPhone());
            }
            if (newData.getClinicAddress() != null) {
                clinic.setClinicAddress(newData.getClinicAddress());
            }
            clinicRepository.save(clinic);
            return new ApiResponse("New Data Uploaded Successfully");
        }).orElseThrow(() -> new ClinicNotFoundException("Clinic doesn't existed by this id : " + clinicId));
    }

    public List<ClinicDto> getAllClinic() {
        return clinicRepository.findAll().stream().map(ClinicMapper::toDto).toList();
    }

    public ClinicDto getClinicById(Long clinicId) {
        return ClinicMapper.toDto(clinicRepository.findById(clinicId).orElseThrow(() -> new ClinicNotFoundException("Clinic not found with clinicId : " + clinicId)));
    }


//    public List<AppointmentDto> getAllAppointmentByClinicId(Long clinicId){
//        List<Appointment> appointments = appointmentRepository.findByAppointment_AppointmentId(clinicId);
//        return AppointmentMapper.toDtoList(appointments);
//    }
}
