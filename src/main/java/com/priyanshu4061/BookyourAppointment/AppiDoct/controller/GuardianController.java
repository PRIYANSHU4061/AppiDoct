package com.priyanshu4061.BookyourAppointment.AppiDoct.controller;

import com.priyanshu4061.BookyourAppointment.AppiDoct.apiResponses.ApiResponse;
import com.priyanshu4061.BookyourAppointment.AppiDoct.dto.GuardianDto;
import com.priyanshu4061.BookyourAppointment.AppiDoct.service.GuardianService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Guardian REST Api",
        description = "For CURD Operations on Guardian"
)

@RestController
@RequestMapping("/api/guardian")
public class GuardianController {
    private final GuardianService guardianService;

    public GuardianController(GuardianService guardianService) {
        this.guardianService = guardianService;
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_GUARDIAN')")
    @PostMapping
    public ResponseEntity<ApiResponse> addGuardian(@RequestBody GuardianDto guardianDto){
        return  ResponseEntity.ok(guardianService.addGuardian(guardianDto));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{guardianId}")
    public ResponseEntity<ApiResponse> deleteGuardian(@PathVariable Long guardianId){
        return ResponseEntity.ok(guardianService.deleteGuardian(guardianId));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_GUARDIAN')")
    @PutMapping("/{guardianId}")
    public ResponseEntity<ApiResponse> updateGuardian(@PathVariable Long guardianId, @RequestBody GuardianDto guardianDto){
        return ResponseEntity.ok(guardianService.updateGuardian(guardianId, guardianDto));
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    @GetMapping
    public ResponseEntity<List<GuardianDto>> getAllCategory() {
        return ResponseEntity.ok(guardianService.getAllGuardian());
    }

    //@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CLINIC')")
    @GetMapping("/{guardianId}")
    public GuardianDto getGuardianById(@PathVariable Long guardianId){
        return guardianService.getGuardianById(guardianId);
    }

}
