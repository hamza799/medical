package com.arivu.springdatajpamultitenant.saas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese;






@Repository
public interface ConsultJpaRepository extends  JpaRepository<consultation_synthese, Long>{

	
	
	@Query(value = "SELECT *  FROM consultation_synthese c WHERE  c.patient_idonglet = :ppatient and c.state_of_delete = 0" , nativeQuery=true)
	List<consultation_synthese> findsyntheseByIdPatient(@Param("ppatient") Long ppatient);
	
	
	

	@Transactional
    @Modifying
    @Query(value ="update consultation_synthese m set m.state_of_delete = 1   "
    		+ "where m.idconsult = :pidsynt", nativeQuery=true)
    void DeleteupdateMaquetteState(@Param(value = "pidsynt") long pidmaquette
    		);

}
