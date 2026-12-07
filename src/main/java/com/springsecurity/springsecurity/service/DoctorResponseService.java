package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.AddDoctorResponse;
import com.springsecurity.springsecurity.dto.DoctorResponseDto;

import java.util.List;

public interface DoctorResponseService {
    List<DoctorResponseDto> getAllDoctorResponse();

    DoctorResponseDto getDoctorResponseById(Long id);

    DoctorResponseDto createNewDoctorResponse(AddDoctorResponse addDoctorResponse);

    void deleteDoctorResponseById(Long id);
}
