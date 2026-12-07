package com.springsecurity.springsecurity.service.impl;

import com.springsecurity.springsecurity.config.MapperConfig;
import com.springsecurity.springsecurity.dto.AddDoctorResponse;
import com.springsecurity.springsecurity.dto.DoctorResponseDto;
import com.springsecurity.springsecurity.entity.DoctorResponse;
import com.springsecurity.springsecurity.repository.DoctorResponseRepository;
import com.springsecurity.springsecurity.service.DoctorResponseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorResponseServiceImpl implements DoctorResponseService {

    private final DoctorResponseRepository doctorResponseRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<DoctorResponseDto> getAllDoctorResponse() {
        List<DoctorResponse> doctorResponseList =  doctorResponseRepository.findAll();
        return doctorResponseList
                .stream()
                .map(doctorResponse -> new DoctorResponseDto(doctorResponse.getId(), doctorResponse.getName(), doctorResponse.getSpecialization(), doctorResponse.getEmail()))
                .toList();
    }

    @Override
    public DoctorResponseDto getDoctorResponseById(Long id) {
        DoctorResponse doctorResponse = doctorResponseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Doctor Response not found with Id: "+ id));
        //Using ModelMapper to convert entity into a DTO object
        return modelMapper.map(doctorResponse, DoctorResponseDto.class);
    }

    @Override
    public DoctorResponseDto createNewDoctorResponse(AddDoctorResponse addDoctorResponse) {
        DoctorResponse newDoctorResponse = modelMapper.map(addDoctorResponse, DoctorResponse.class);
        DoctorResponse doctorResponse = doctorResponseRepository.save(newDoctorResponse);
        return modelMapper.map(doctorResponse, DoctorResponseDto.class);
    }

    @Override
    public void deleteDoctorResponseById(Long id) {
        if(!doctorResponseRepository.existsById(id)) {
            throw new IllegalArgumentException("Doctor response not found for Id: "+ id);
        }
        doctorResponseRepository.deleteById(id);
    }
}
