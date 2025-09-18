package com.priyanshu4061.BookyourAppointment.AppiDoct.controller;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.AppointmentDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@Tag(
        name = "Appointment REST Api",
        description = "For CURD Operations on Appointments"
)

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;


    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }


    @Operation(
            summary = "Appointment Book Api",
            description = "This is for booking an appointment"
    )
    //@PreAuthorize("hasAuthority('ROLE_GUARDIAN')")
    @PostMapping("/book/{doctorId}/{guardianId}/{patientId}")
    public ResponseEntity<ApiResponse> bookAppointment(@RequestBody AppointmentDto appointmentDto,
                                                       @PathVariable Long doctorId,
                                                       @PathVariable Long guardianId,
                                                       @PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.bookAppointment(appointmentDto, doctorId, guardianId, patientId));
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN, ROLE_CLINIC)")
    @GetMapping("/clinic/{clinicId}")
    public List<AppointmentDto> getAppointmentsByClinic(@PathVariable Long clinicId) {
        return appointmentService.getAppointmentsByClinic(clinicId);
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    @GetMapping
    public List<AppointmentDto> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_ CLINIC')")
    @GetMapping("/{appointmentId}")
    public AppointmentDto getAppointmentById(@PathVariable Long appointmentId) {
        return appointmentService.getAppointmentById(appointmentId);
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_ CLINIC')")
    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<ApiResponse> deleteAppointment(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(appointmentService.deleteAppointment(appointmentId));
    }


    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    @PutMapping("/{appointmentId}")
    public ResponseEntity<ApiResponse> updateAppointment(@PathVariable Long appointmentId, @RequestBody AppointmentDto dto) {
        return ResponseEntity.ok(appointmentService.updateAppointment(appointmentId, dto));
    }


    //It is for Doctor
    @GetMapping("doctor/{doctorId}")
    public ResponseEntity<List<AppointmentDto>> getAllAppointmentByDoctorId(@PathVariable Long doctorId){
        return ResponseEntity.ok(appointmentService.getAllAppointmentByDoctorId(doctorId));
    }

    //It is for Guardian
    @GetMapping("guardian/{guardianId}")
    public ResponseEntity<List<AppointmentDto>> getAllAppointmentByGuardianId(@PathVariable Long guardianId){
        return ResponseEntity.ok(appointmentService.getAllAppointmentByGuardianId(guardianId));
    }
}
