package com.application.repository;
 
import java.util.Optional;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
 
import com.application.entity.StudentAcademicDetails;
import com.application.entity.StudentAddress;
 
@Repository
public interface StudentAddressRepository extends JpaRepository<StudentAddress, Integer>{
 
	Optional<StudentAddress> findByStudentAcademicDetails(StudentAcademicDetails studentAcademicDetails);	
	@Query("SELECT a FROM StudentAddress a WHERE a.studentAcademicDetails = :academic AND a.is_active = :isActive")
	Optional<StudentAddress> findByStudentAcademicDetailsAndIsActive(@Param("academic") StudentAcademicDetails academic, @Param("isActive") Integer isActive);}