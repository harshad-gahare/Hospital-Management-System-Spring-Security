package com.springsecurity.springsecurity.controller;

import com.springsecurity.springsecurity.dto.AddPatientDto;
import com.springsecurity.springsecurity.dto.PatientDto;
import com.springsecurity.springsecurity.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<List<PatientDto>> getAllPatient() {
        return ResponseEntity.ok(patientService.getAllPatient());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(patientService.getPatientById(id));
    }

    @PostMapping
    public ResponseEntity<PatientDto> createPatient(@RequestBody AddPatientDto addPatientDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.createPatient(addPatientDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatientById(@PathVariable Long id) {
        patientService.deletePatientById(id);
        log.info("Patient response deleted successfully for id: {}", id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientDto> updatePatient(@PathVariable Long id, @RequestBody AddPatientDto addPatientDto) {
        return ResponseEntity.ok(patientService.updatePatient(id, addPatientDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PatientDto> updatePartialPatient(@PathVariable Long id, @RequestBody Map<String, Object> values) {
        return ResponseEntity.ok(patientService.updatePartialPatient(id, values));
    }
}
