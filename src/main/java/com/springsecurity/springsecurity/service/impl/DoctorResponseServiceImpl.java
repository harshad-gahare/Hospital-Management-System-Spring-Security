package com.springsecurity.springsecurity.service.impl;

import com.springsecurity.springsecurity.dto.AddDoctorResponseDto;
import com.springsecurity.springsecurity.dto.DoctorResponseDto;
import com.springsecurity.springsecurity.entity.DoctorResponse;
import com.springsecurity.springsecurity.repository.DoctorResponseRepository;
import com.springsecurity.springsecurity.service.DoctorResponseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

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
    public DoctorResponseDto createNewDoctorResponse(AddDoctorResponseDto addDoctorResponseDto) {
        DoctorResponse newDoctorResponse = modelMapper.map(addDoctorResponseDto, DoctorResponse.class);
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

    @Override
    public DoctorResponseDto updateDoctorResponse(Long id, AddDoctorResponseDto addDoctorResponseDto) {
        DoctorResponse doctorResponse = doctorResponseRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor Response not found with Id: "+ id));
        modelMapper.map(addDoctorResponseDto, doctorResponse);

        doctorResponse = doctorResponseRepository.save(doctorResponse);
        return modelMapper.map(doctorResponse, DoctorResponseDto.class);
    }

    @Override
    public DoctorResponseDto updatePartialDoctorResponse(Long id, Map<String, Object> updates) {
        DoctorResponse doctorResponse = doctorResponseRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor Response not found with Id: "+ id));

        updates.forEach((field, value) -> {
            switch(field) {
                case "name":
                    doctorResponse.setName((String) value);
                    break;
                case "email":
                    doctorResponse.setEmail((String) value);
                    break;
                case "specialization":
                    doctorResponse.setSpecialization((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });

        DoctorResponse updatedDoctorResponse = doctorResponseRepository.save(doctorResponse);
        return modelMapper.map(updatedDoctorResponse, DoctorResponseDto.class);
    }
}
