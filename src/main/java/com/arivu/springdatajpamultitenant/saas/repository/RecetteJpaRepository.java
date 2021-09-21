package com.arivu.springdatajpamultitenant.saas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.arivu.springdatajpamultitenant.saas.model.Recette;
import com.arivu.springdatajpamultitenant.saas.web.dto.RecetteDto;


@Repository
public interface RecetteJpaRepository extends  JpaRepository<Recette, Long>{ 
	
	 @Query(nativeQuery = true,value = "call getAllRecette")
	 List<String>  findAllRecetteStored();
	 
	 @Query(nativeQuery = true,value = "call getAllDepense")
	 List<String>  findAllDepenseStored();
	 
		@Transactional
	    @Modifying
	    @Query(value ="update recette m set m.state_of_delete = 1   "
	    		+ "where m.id = :pid", nativeQuery=true)
	    void DeleteupdateRecetteState(@Param(value = "pid") long pid
	    		);
	 
		 @Query(nativeQuery = true,value = "select sum(tarif_consultation) from recette where state_of_delete=0;")
		 Integer sumAllRecette();
		 
		 
		 @Query(nativeQuery = true,value = "select sum(montant) from depense where state_of_delete=0;")
		 Integer sumAllDepense();
		
}
