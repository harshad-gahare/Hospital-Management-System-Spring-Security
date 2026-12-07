package com.springsecurity.springsecurity.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientResponseDto<BloodGroupType> {
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
}
