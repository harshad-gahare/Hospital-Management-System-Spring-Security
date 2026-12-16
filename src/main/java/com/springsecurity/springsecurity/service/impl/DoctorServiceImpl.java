package com.springsecurity.springsecurity.service.impl;

import com.springsecurity.springsecurity.dto.AddDoctorDto;
import com.springsecurity.springsecurity.dto.DoctorDto;
import com.springsecurity.springsecurity.entity.Doctor;
import com.springsecurity.springsecurity.repository.DoctorRepository;
import com.springsecurity.springsecurity.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<DoctorDto> getAllDoctors() {
        List<Doctor> doctorList =  doctorRepository.findAll();
        return doctorList
                .stream()
                .map(doctor -> new DoctorDto(doctor.getId(), doctor.getName(), doctor.getSpecialization(), doctor.getEmail()))
                .toList();
    }

    @Override
    public DoctorDto getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Doctor Response not found with Id: "+ id));
        //Using ModelMapper to convert entity into a DTO object
        return modelMapper.map(doctor, DoctorDto.class);
    }

    @Override
    public DoctorDto createNewDoctor(AddDoctorDto addDoctorDto) {
        Doctor newDoctor = modelMapper.map(addDoctorDto, Doctor.class);
        Doctor doctor = doctorRepository.save(newDoctor);
        return modelMapper.map(doctor, DoctorDto.class);
    }

    @Override
    public void deleteDoctorById(Long id) {
        if(!doctorRepository.existsById(id)) {
            throw new IllegalArgumentException("Doctor response not found for Id: "+ id);
        }
        doctorRepository.deleteById(id);
    }

    @Override
    public DoctorDto updateDoctor(Long id, AddDoctorDto addDoctorDto) {
        Doctor doctor = doctorRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor Response not found with Id: "+ id));
        modelMapper.map(addDoctorDto, doctor);

        doctor = doctorRepository.save(doctor);
        return modelMapper.map(doctor, DoctorDto.class);
    }

    @Override
    public DoctorDto updatePartialDoctor(Long id, Map<String, Object> updates) {
        Doctor doctor = doctorRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor Response not found with Id: "+ id));

        updates.forEach((field, value) -> {
            switch(field) {
                case "name":
                    doctor.setName((String) value);
                    break;
                case "email":
                    doctor.setEmail((String) value);
                    break;
                case "specialization":
                    doctor.setSpecialization((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });

        Doctor updatedDoctor = doctorRepository.save(doctor);
        return modelMapper.map(updatedDoctor, DoctorDto.class);
    }
}
