package com.arivu.springdatajpamultitenant.saas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Unite_donnee_ophta;



@Repository
public interface Unite_donnee_ophtaJpaRepository  extends  JpaRepository<Unite_donnee_ophta, Long> {

	
	@Transactional
    @Modifying
    @Query(value ="update unite_donnee_ophta u set u.name = :pname ,u.section_ophta_idsection_ophta = :psection_ophta_idsection_ophta   "
    		+ "where u.idunite_donne_ophta = :pidunite_donne_ophta", nativeQuery=true)
    void updateUnite_donnee(@Param(value = "pidunite_donne_ophta") long pidunite_donne_ophta
    		, @Param(value = "pname") String name
    		, @Param(value = "psection_ophta_idsection_ophta") Long psection_ophta_idsection_ophta);

	
	
	

	@Transactional
    @Modifying
    @Query(value ="update unite_donnee_ophta u set u.state_of_delete = true   "
    		+ "where u.idunite_donne_ophta = :pidunite_donne_ophta", nativeQuery=true)
    void DeleteupdateUniteDonneState(@Param(value = "pidunite_donne_ophta") long pidsection_ophta
    		);
	
	
	@Query(value = "SELECT * FROM unite_donnee_ophta u  WHERE  u.section_ophta_idsection_ophta = :pidsection_ophta and u.state_of_delete = false  " , nativeQuery=true)
	 List<Unite_donnee_ophta>  findUniteByIdSection(@Param("pidsection_ophta") Long pidsection_ophta);
    		
}
