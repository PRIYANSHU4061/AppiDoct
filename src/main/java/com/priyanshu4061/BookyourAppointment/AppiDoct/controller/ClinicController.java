package com.priyanshu4061.BookyourAppointment.AppiDoct.controller;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.ClinicDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.service.ClinicService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Clinic REST Api",
        description = "For CURD Operations on Clinic"
)
@RestController
@RequestMapping("/api/clinic")
public class ClinicController {
    private final ClinicService clinicService;

    public ClinicController(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC')")
    @PostMapping
    public ResponseEntity<ApiResponse> addClinic(@RequestBody ClinicDto clinicDto){
        clinicService.addClinic(clinicDto);
        return ResponseEntity.ok(clinicService.addClinic(clinicDto));
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{clinicId}")
    public ResponseEntity<ApiResponse> deleteClinic(@PathVariable Long clinicId, @RequestBody ClinicDto clinicDto){
        return ResponseEntity.ok(clinicService.deleteClinic(clinicId));
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC')")
    @PutMapping("/{clinicId}")
    public ResponseEntity<ApiResponse> updateClinic(@PathVariable Long clinicId, @RequestBody ClinicDto clinicDto) {
        return ResponseEntity.ok(clinicService.updateClinic(clinicId, clinicDto));
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_GUARDIAN')")
    @GetMapping
    public List<ClinicDto> getAllClinic(){
        return clinicService.getAllClinic();
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_GUARDIAN')")
    @GetMapping("/{clinicId}")
    public ClinicDto getClinicById(@PathVariable Long clinicId){
        return clinicService.getClinicById(clinicId);
    }


//    @GetMapping("appointment/{appointmentId}")
//    public ResponseEntity<List<AppointmentDto>> getAllAppointmentByClinicId(@PathVariable Long clinicId){
//        return ResponseEntity.ok(clinicService.getAllAppointmentByClinicId(clinicId));
//    }
}