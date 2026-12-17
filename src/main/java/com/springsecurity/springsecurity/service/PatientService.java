package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.AddPatientDto;
import com.springsecurity.springsecurity.dto.PatientDto;

import java.util.List;
import java.util.Map;

public interface PatientService {
    List<PatientDto> getAllPatient();

    PatientDto getPatientById(Long id);

    PatientDto createPatient(AddPatientDto addPatientDto);

    void deletePatientById(Long id);

    PatientDto updatePatient(Long id, AddPatientDto addPatientDto);

    PatientDto updatePartialPatient(Long id, Map<String, Object> values);
}
