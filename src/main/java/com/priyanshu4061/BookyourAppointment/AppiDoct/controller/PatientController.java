package com.priyanshu4061.BookyourAppointment.AppiDoct.controller;

import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.PatientDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.mapper.PatientMapper;
import com.priyanshu4061.BookyourAppointment.AppiDoct.service.PatientService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Patient REST Api",
        description = "For CURD Operations on Patient"
)

@RestController
@RequestMapping("/api/patient")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<PatientDto> addPatient(@RequestBody PatientDto patientDto){
        return ResponseEntity.ok(patientService.addPatient(patientDto));
    }

    @DeleteMapping("/{patientId}")
    public String deletePatient(@PathVariable Long patientId){
        ResponseEntity.ok(patientService.deletePatient(patientId));
        return "Patient Deleted";
    }

    @GetMapping
    public List<PatientDto> getAllPatient(){
        return patientService.getAllPatient().stream().map(PatientMapper::toDto).toList();
    }


    @GetMapping("/{patientId}")
    public PatientDto getPatientByID(@PathVariable Long patientId){
        return patientService.getPatientById(patientId);
    }

    @GetMapping("/guardian/{guardianId}")
    public ResponseEntity<List<PatientDto>> getAllPatientByGuardianId(@PathVariable Long guardianId){
        return ResponseEntity.ok(patientService.getAllPatientWithGuardianId(guardianId));
    }
}
