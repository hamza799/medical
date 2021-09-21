package com.arivu.springdatajpamultitenant.saas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.arivu.springdatajpamultitenant.saas.model.Maquette_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Patient2;


@Repository
public interface Maquette_ohptaJpaRepository  extends  JpaRepository<Maquette_ophta, Long>{

	
	
	
	
	@Query(value = "SELECT * FROM maquette_ophta m WHERE   m.state_of_delete = false " , nativeQuery=true)
	List<Maquette_ophta> findAllDeleteStatus();
	
	
	@Query(value = "SELECT * FROM maquette_ophta m WHERE  m.idmaquette = :pidmaquette and m.state_of_delete = false   " , nativeQuery=true)
	Maquette_ophta findmaquette_ohptaById(@Param("pidmaquette") Long pidmaquette);
	
	
	
	
	@Query(value = "SELECT * FROM maquette_ophta m WHERE   m.state_of_delete = false and   m.maquettename = :pmaquettename limit 1" , nativeQuery=true)
	Maquette_ophta findmaquette_ohptaByName(@Param("pmaquettename") String pmaquettename);
	
	@Transactional
    @Modifying
    @Query(value ="update maquette_ophta m set m.maquettename = :pmaquettename   "
    		+ "where m.idmaquette = :pidmaquette", nativeQuery=true)
    void updateMaquette(@Param(value = "pidmaquette") long pidmaquette
    		, @Param(value = "pmaquettename") String pmaquettename);
	
	
	@Transactional
    @Modifying
    @Query(value ="update maquette_ophta m set m.state_of_delete = true   "
    		+ "where m.idmaquette = :pidmaquette", nativeQuery=true)
    void DeleteupdateMaquetteState(@Param(value = "pidmaquette") long pidmaquette
    		);

}
