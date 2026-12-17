package com.springsecurity.springsecurity.controller;

import com.springsecurity.springsecurity.dto.AddDoctorDto;
import com.springsecurity.springsecurity.dto.DoctorDto;
import com.springsecurity.springsecurity.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/doctor")
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public List<DoctorDto> getAllDoctors(){
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public DoctorDto getDoctorDtoById(@PathVariable Long id) {
        return doctorService.getDoctorById(id);
    }

    @PostMapping
    public ResponseEntity<DoctorDto> addDoctorResponse(@RequestBody AddDoctorDto addDoctorDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.createNewDoctor(addDoctorDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctorResponse(@PathVariable Long id) {
        doctorService.deleteDoctorById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorDto> updateDoctorResponse(@PathVariable Long id,
                                                          @RequestBody AddDoctorDto addDoctorDto) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, addDoctorDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DoctorDto> updatePartialDoctorResponse(@PathVariable Long id,
                                                                 @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(doctorService.updatePartialDoctor(id, updates));
    }
}
