package com.priyanshu4061.BookyourAppointment.AppiDoct.controller;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.ClinicDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.DoctorDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.service.DoctorService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@Tag(
        name = "Doctors REST Api",
        description = "For CURD Operations on Doctors "
)
@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC')")
    @PostMapping
    public ResponseEntity<ApiResponse> addDoctor(@RequestBody DoctorDto doctorDto){
        doctorService.addDoctor(doctorDto);
        return ResponseEntity.ok(doctorService.addDoctor(doctorDto));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC')")
    @DeleteMapping("/{doctorId}")
    public ResponseEntity<ApiResponse> deleteDoctor(@PathVariable Long doctorId){
        return ResponseEntity.ok(doctorService.deleteDoctor(doctorId));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC')")
    @PutMapping("/{doctorId}")
    public ResponseEntity<ApiResponse> updateClinic(@PathVariable Long doctorId, @RequestBody DoctorDto doctorDto) {
        return ResponseEntity.ok(doctorService.updateDoctor(doctorId, doctorDto));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC', 'ROLE_GUARDIAN')")
    @GetMapping
    public List<DoctorDto> getAllDoctor(){
        return doctorService.getAllDoctor();
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC', 'ROLE_GUARDIAN')")
    @GetMapping("/{doctorId}")
    public ResponseEntity<DoctorDto> getDoctorById(@PathVariable Long doctorId){
        return ResponseEntity.ok(doctorService.getDoctorById(doctorId));
    }

    @GetMapping("clinic/{clinicId}")
    public ResponseEntity<List<DoctorDto>> getDoctorByClinicId(@PathVariable Long clinicId){
        return ResponseEntity.ok(doctorService.getAllDoctorsByClinicId(clinicId));
    }



}
