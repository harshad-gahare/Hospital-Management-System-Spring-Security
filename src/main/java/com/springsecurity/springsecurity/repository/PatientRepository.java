package com.springsecurity.springsecurity.repository;

import com.springsecurity.springsecurity.entity.Patient;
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
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
    List<Patient> findPatientByBloodGroup(BloodGroupType bloodGroupType);

/*  @Query("SELECT p FROM Patient p WHERE p.bloodGroup = :bloodGroup")
    List<Patient> findPatientByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroupType);*/

    @Query("SELECT p.bloodGroup, COUNT(p) FROM Patient p GROUP BY p.bloodGroup")
    List<Object[]> groupPatientsByBloodGroup();

    @Transactional
    @Modifying
    @Query("UPDATE Patient p set p.name = :name WHERE p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);

    @Query(value = "select * from patient", nativeQuery = true )
    Page<Patient> getAllPagination(Pageable pageable);
}
