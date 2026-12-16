package com.springsecurity.springsecurity.service.impl;

import com.springsecurity.springsecurity.dto.AddPatientDto;
import com.springsecurity.springsecurity.dto.PatientDto;
import com.springsecurity.springsecurity.entity.Patient;
import com.springsecurity.springsecurity.entity.type.BloodGroupType;
import com.springsecurity.springsecurity.repository.PatientRepository;
import com.springsecurity.springsecurity.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PatientDto> getAllPatient() {
        List<Patient> patient = patientRepository.findAll();
        return patient.stream()
                .map(pr -> new PatientDto(pr.getId(),
                        pr.getName(),
                        pr.getGender(),
                        pr.getBirthDate(),
                        pr.getBloodGroup())
                )
                .toList();
    }

    @Override
    public PatientDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Patient response not found by Id: "+id));
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public PatientDto createPatient(AddPatientDto addPatientDto) {
        Patient patient = patientRepository.save(
                modelMapper.map(addPatientDto, Patient.class)
        );
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public void deletePatientById(Long id) {
        if(!patientRepository.existsById(id))
            throw new IllegalArgumentException("Patient response not found by id: " + id);

        patientRepository.deleteById(id);
    }

    @Override
    public PatientDto updatePatient(Long id, AddPatientDto addPatientDto) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException("Could not find patient response with id: "+id)
                );
        modelMapper.map(addPatientDto, patient);
        patientRepository.save(patient);
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public PatientDto updatePartialPatient(Long id, Map<String, Object> values) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(
                        () -> new IllegalArgumentException("Could not find patient response with id: "+id)
                );
        values.forEach((field, value) -> {
            switch(field) {
                case "name":
                    patient.setName((String) value);
                    break;
                case "birthDate":
                    patient.setBirthDate(LocalDate.parse((String) value));
                    break;
                case "bloodGroup":
                    patient.setBloodGroup(BloodGroupType.valueOf((String) value));
                    break;
                case "gender":
                    patient.setGender((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported field");
            }
        });
        Patient savedPatient = patientRepository.save(patient);
        return modelMapper.map(savedPatient, PatientDto.class);
    }
}
