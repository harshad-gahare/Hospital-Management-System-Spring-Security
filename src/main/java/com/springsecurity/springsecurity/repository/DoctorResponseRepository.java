package com.springsecurity.springsecurity.repository;

import com.springsecurity.springsecurity.entity.DoctorResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorResponseRepository extends JpaRepository<DoctorResponse, Long> {
}
