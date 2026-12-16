package com.springsecurity.springsecurity.service.impl;

import com.springsecurity.springsecurity.entity.Patient;
import com.springsecurity.springsecurity.entity.type.BloodGroupType;
import com.springsecurity.springsecurity.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testGetPatientByBloodGroup() {
        List<Patient> patientRespons = patientRepository
                .findPatientByBloodGroup(BloodGroupType.AB_POSITIVE);

        System.out.println("\n==============================================");

        for(Patient pr: patientRespons)
            System.out.println(pr.getBloodGroup() +" | "+ pr.getId() +" | "+ pr.getName() +" | "+ pr.getGender() +" | "+ pr.getBirthDate());

        System.out.println("==============================================\n");
    }

    @Test
    public void testGroupPatientsByBloodGroup() {
        List<Object[]> patientResponses = patientRepository.groupPatientsByBloodGroup();

        for (Object[] object: patientResponses)
            System.out.println(object[0] +" | "+ object[1]);
    }

    @Test
    public void testUpdatePatientNameById() {
        int count = patientRepository.updateNameWithId("Sam", 2L);

        System.out.println("\n==============================================");
        System.out.println("Number of rows updated: "+count);
        System.out.println("==============================================\n");
    }

    @Test
    public void testPagination(){
        //Page<PatientResponse> patientResponses = patientResponseRepository.getAllPagination(PageRequest.of(1,4));
        Page<Patient> patientResponses = patientRepository.getAllPagination(
                PageRequest.of(0,4, Sort.by("name"))
        );

        for(Patient pr: patientResponses)
            System.out.println(pr.getBloodGroup() +" | "+ pr.getId() +" | "+ pr.getName() +" | "+ pr.getGender() +" | "+ pr.getBirthDate());
    }

}
