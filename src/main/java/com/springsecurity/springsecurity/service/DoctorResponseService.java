package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.AddDoctorResponse;
import com.springsecurity.springsecurity.dto.DoctorResponseDto;

import java.util.List;
import java.util.Map;

public interface DoctorResponseService {
    List<DoctorResponseDto> getAllDoctorResponse();

    DoctorResponseDto getDoctorResponseById(Long id);

    DoctorResponseDto createNewDoctorResponse(AddDoctorResponse addDoctorResponse);

    void deleteDoctorResponseById(Long id);

    DoctorResponseDto updateDoctorResponse(Long id, AddDoctorResponse addDoctorResponse);

    DoctorResponseDto updatePartialDoctorResponse(Long id, Map<String, Object> updates);
}
