package com.springsecurity.springsecurity.controller;

import com.springsecurity.springsecurity.dto.AddPatientResponseDto;
import com.springsecurity.springsecurity.dto.PatientResponseDto;
import com.springsecurity.springsecurity.service.PatientResponseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/patient-response")
@RequiredArgsConstructor
public class PatientResponseController {

    private final PatientResponseService patientResponseService;

    @GetMapping
    public ResponseEntity<List<PatientResponseDto>> getAllPatientResponse() {
        return ResponseEntity.ok(patientResponseService.getAllPatientResponses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDto> getPatientResponseById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(patientResponseService.getPatientResponseById(id));
    }

    @PostMapping
    public ResponseEntity<PatientResponseDto> createPatientResponse(@RequestBody AddPatientResponseDto addPatientResponseDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientResponseService.createPatientResponse(addPatientResponseDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatientResponseById(@PathVariable Long id) {
        patientResponseService.deletePatientResponseById(id);
        log.info("Patient response deleted successfully for id: {}", id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDto> updatePatientResponse(@PathVariable Long id, @RequestBody AddPatientResponseDto addPatientResponseDto) {
        return ResponseEntity.ok(patientResponseService.updatePatientResponse(id, addPatientResponseDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PatientResponseDto> updatePartialPatientResponse(@PathVariable Long id, @RequestBody Map<String, Object> values) {
        return ResponseEntity.ok(patientResponseService.updatePartialPatientResponse(id, values));
    }
}
