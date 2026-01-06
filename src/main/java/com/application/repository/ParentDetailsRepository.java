package com.application.repository;
 
import java.util.List;
import java.util.Optional;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
 
import com.application.entity.ParentDetails;
import com.application.entity.StudentAcademicDetails;
 
@Repository
public interface ParentDetailsRepository extends JpaRepository<ParentDetails, Integer> {
 
	List<ParentDetails> findByStudentAcademicDetails(StudentAcademicDetails academicDetails);
 
	Optional<ParentDetails> findByStudentAcademicDetailsAndStudentRelationRelationId(
			StudentAcademicDetails academicDetails, int relationId);
 
	@Query("SELECT p FROM ParentDetails p WHERE p.studentAcademicDetails = :academic AND p.studentRelation.relationId = :relationId AND p.is_active = :isActive")
    Optional<ParentDetails> findByStudentAcademicDetailsAndStudentRelationRelationIdAndIsActive(
        @Param("academic") StudentAcademicDetails academic, 
        @Param("relationId") int relationId, 
        @Param("isActive") int isActive
    );}