package com.springsecurity.springsecurity.service.impl;

import com.springsecurity.springsecurity.dto.AddPatientResponseDto;
import com.springsecurity.springsecurity.dto.PatientResponseDto;
import com.springsecurity.springsecurity.entity.PatientResponse;
import com.springsecurity.springsecurity.entity.type.BloodGroupType;
import com.springsecurity.springsecurity.repository.PatientResponseRepository;
import com.springsecurity.springsecurity.service.PatientResponseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PatientResponseServiceImpl implements PatientResponseService {

    private final PatientResponseRepository patientResponseRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PatientResponseDto> getAllPatientResponses() {
        List<PatientResponse> patientResponses = patientResponseRepository.findAll();
        return patientResponses.stream()
                .map(pr -> new PatientResponseDto(pr.getId(),
                        pr.getName(),
                        pr.getGender(),
                        pr.getBirthDate(),
                        pr.getBloodGroup())
                )
                .toList();
    }

    @Override
    public PatientResponseDto getPatientResponseById(Long id) {
        PatientResponse patientResponse = patientResponseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Patient response not found by Id: "+id));
        return modelMapper.map(patientResponse, PatientResponseDto.class);
    }

    @Override
    public PatientResponseDto createPatientResponse(AddPatientResponseDto addPatientResponseDto) {
        PatientResponse patientResponse = patientResponseRepository.save(
                modelMapper.map(addPatientResponseDto, PatientResponse.class)
        );
        return modelMapper.map(patientResponse, PatientResponseDto.class);
    }

    @Override
    public void deletePatientResponseById(Long id) {
        if(!patientResponseRepository.existsById(id))
            throw new IllegalArgumentException("Patient response not found by id: " + id);

        patientResponseRepository.deleteById(id);
    }

    @Override
    public PatientResponseDto updatePatientResponse(Long id, AddPatientResponseDto addPatientResponseDto) {
        PatientResponse patientResponse = patientResponseRepository.findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException("Could not find patient response with id: "+id)
                );
        modelMapper.map(addPatientResponseDto, patientResponse);
        patientResponseRepository.save(patientResponse);
        return modelMapper.map(patientResponse, PatientResponseDto.class);
    }

    @Override
    public PatientResponseDto updatePartialPatientResponse(Long id, Map<String, Object> values) {
        PatientResponse patientResponse = patientResponseRepository.findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException("Could not find patient response with id: "+id)
                );
        values.forEach((field, value) -> {
            switch(field) {
                case "name":
                    patientResponse.setName((String) value);
                    break;
                case "birthDate":
                    patientResponse.setBirthDate(LocalDate.parse((String) value));
                    break;
                case "bloodGroup":
                    patientResponse.setBloodGroup(BloodGroupType.valueOf((String) value));
                    break;
                case "gender":
                    patientResponse.setGender((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported field");
            }
        });
        PatientResponse savedPatientResponse = patientResponseRepository.save(patientResponse);
        return modelMapper.map(savedPatientResponse, PatientResponseDto.class);
    }
}
