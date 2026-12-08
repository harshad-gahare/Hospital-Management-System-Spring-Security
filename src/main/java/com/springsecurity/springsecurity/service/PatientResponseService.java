package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.AddPatientResponseDto;
import com.springsecurity.springsecurity.dto.PatientResponseDto;

import java.util.List;
import java.util.Map;

public interface PatientResponseService {
    List<PatientResponseDto> getAllPatientResponses();

    PatientResponseDto getPatientResponseById(Long id);

    PatientResponseDto createPatientResponse(AddPatientResponseDto addPatientResponseDto);

    void deletePatientResponseById(Long id);

    PatientResponseDto updatePatientResponse(Long id, AddPatientResponseDto addPatientResponseDto);

    PatientResponseDto updatePartialPatientResponse(Long id, Map<String, Object> values);
}
