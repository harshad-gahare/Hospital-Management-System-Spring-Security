package com.springsecurity.springsecurity.dto;

import lombok.Data;

@Data
public class AddDoctorResponseDto {
    private String name;
    private String specialization;
    private String email;
}
