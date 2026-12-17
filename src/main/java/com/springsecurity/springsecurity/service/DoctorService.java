package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.AddDoctorDto;
import com.springsecurity.springsecurity.dto.DoctorDto;

import java.util.List;
import java.util.Map;

public interface DoctorService {
    List<DoctorDto> getAllDoctors();

    DoctorDto getDoctorById(Long id);

    DoctorDto createNewDoctor(AddDoctorDto addDoctorDto);

    void deleteDoctorById(Long id);

    DoctorDto updateDoctor(Long id, AddDoctorDto addDoctorDto);

    DoctorDto updatePartialDoctor(Long id, Map<String, Object> updates);
}
