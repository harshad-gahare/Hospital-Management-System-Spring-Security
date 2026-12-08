package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.AddDoctorResponseDto;
import com.springsecurity.springsecurity.dto.DoctorResponseDto;

import java.util.List;
import java.util.Map;

public interface DoctorResponseService {
    List<DoctorResponseDto> getAllDoctorResponse();

    DoctorResponseDto getDoctorResponseById(Long id);

    DoctorResponseDto createNewDoctorResponse(AddDoctorResponseDto addDoctorResponseDto);

    void deleteDoctorResponseById(Long id);

    DoctorResponseDto updateDoctorResponse(Long id, AddDoctorResponseDto addDoctorResponseDto);

    DoctorResponseDto updatePartialDoctorResponse(Long id, Map<String, Object> updates);
}
