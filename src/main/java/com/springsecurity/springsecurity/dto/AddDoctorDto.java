package com.springsecurity.springsecurity.dto;

import lombok.Data;

@Data
public class AddDoctorDto {
    private String name;
    private String specialization;
    private String email;
}
