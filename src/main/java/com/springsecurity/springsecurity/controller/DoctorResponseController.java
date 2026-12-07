package com.springsecurity.springsecurity.controller;

import com.springsecurity.springsecurity.dto.AddDoctorResponse;
import com.springsecurity.springsecurity.dto.DoctorResponseDto;
import com.springsecurity.springsecurity.service.DoctorResponseService;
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

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/doctor-response")
public class DoctorResponseController {

    private final DoctorResponseService doctorResponseService;

    @GetMapping
    public List<DoctorResponseDto> getAllDoctorResponse(){
        return doctorResponseService.getAllDoctorResponse();
    }

    @GetMapping("/{id}")
    public DoctorResponseDto getDoctorResponseDtoById(@PathVariable Long id) {
        return doctorResponseService.getDoctorResponseById(id);
    }

    @PostMapping
    public ResponseEntity<DoctorResponseDto> addDoctorResponse(@RequestBody AddDoctorResponse addDoctorResponse) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorResponseService.createNewDoctorResponse(addDoctorResponse));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctorResponse(@PathVariable Long id) {
        doctorResponseService.deleteDoctorResponseById(id);
        return ResponseEntity.noContent().build();
    }
}
