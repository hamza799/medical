package com.arivu.springdatajpamultitenant.saas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;


@Repository
public interface DossierMedicalJpaRepository extends  JpaRepository<dossier_medical, Long>{ 
	
	
	  @Query(value = "SELECT * FROM dossier_medical c WHERE  c.id = :pdossier" , nativeQuery=true)
	  dossier_medical finddossierById(@Param("pdossier") Long pdossier);
	  
	  @Query(value = "SELECT * FROM dossier_medical c WHERE  c.patient_idonglet = :ppatient " , nativeQuery=true)
	  dossier_medical finddossierByIdPatient(@Param("ppatient") Long ppatient);
	  
	  
	  
	  
	  
	  
	  
}
