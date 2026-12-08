package com.springsecurity.springsecurity.service.impl;

import com.springsecurity.springsecurity.entity.PatientResponse;
import com.springsecurity.springsecurity.entity.type.BloodGroupType;
import com.springsecurity.springsecurity.repository.PatientResponseRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class PatientResponseTest {

    @Autowired
    private PatientResponseRepository patientResponseRepository;

    @Test
    public void testGetPatientByBloodGroup() {
        List<PatientResponse> patientResponses = patientResponseRepository
                .findPatientByBloodGroup(BloodGroupType.AB_POSITIVE);

        System.out.println("\n==============================================");

        for(PatientResponse pr: patientResponses)
            System.out.println(pr.getBloodGroup() +" | "+ pr.getId() +" | "+ pr.getName() +" | "+ pr.getGender() +" | "+ pr.getBirthDate());

        System.out.println("==============================================\n");
    }

    @Test
    public void testGroupPatientsByBloodGroup() {
        List<Object[]> patientResponses = patientResponseRepository.groupPatientsByBloodGroup();

        for (Object[] object: patientResponses)
            System.out.println(object[0] +" | "+ object[1]);
    }

    @Test
    public void testUpdatePatientNameById() {
        int count = patientResponseRepository.updateNameWithId("Sam", 2L);

        System.out.println("\n==============================================");
        System.out.println("Number of rows updated: "+count);
        System.out.println("==============================================\n");
    }

    @Test
    public void testPagination(){
        //Page<PatientResponse> patientResponses = patientResponseRepository.getAllPagination(PageRequest.of(1,4));
        Page<PatientResponse> patientResponses = patientResponseRepository.getAllPagination(
                PageRequest.of(0,4, Sort.by("name"))
        );

        for(PatientResponse pr: patientResponses)
            System.out.println(pr.getBloodGroup() +" | "+ pr.getId() +" | "+ pr.getName() +" | "+ pr.getGender() +" | "+ pr.getBirthDate());
    }

}
