package com.springsecurity.springsecurity.repository;

import com.springsecurity.springsecurity.entity.PatientResponse;
import com.springsecurity.springsecurity.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientResponseRepository extends JpaRepository<PatientResponse, Long> {

    @Query("SELECT p FROM PatientResponse p WHERE p.bloodGroup = ?1")
    List<PatientResponse> findPatientByBloodGroup(BloodGroupType bloodGroupType);

/*  @Query("SELECT p FROM PatientResponse p WHERE p.bloodGroup = :bloodGroup")
    List<PatientResponse> findPatientByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroupType);*/

    @Query("SELECT p.bloodGroup, COUNT(p) FROM PatientResponse p GROUP BY p.bloodGroup")
    List<Object[]> groupPatientsByBloodGroup();

    @Transactional
    @Modifying
    @Query("UPDATE PatientResponse p set p.name = :name WHERE p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query(value = "select * from patient_response", nativeQuery = true )
    Page<PatientResponse> getAllPagination(Pageable pageable);
}
