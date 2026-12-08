package com.springsecurity.springsecurity.repository;

import com.springsecurity.springsecurity.entity.PatientResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientResponseRepository extends JpaRepository<PatientResponse, Long> {
}
