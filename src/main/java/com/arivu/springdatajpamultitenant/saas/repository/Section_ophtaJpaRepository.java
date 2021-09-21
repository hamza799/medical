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
import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;


@Repository
public interface Section_ophtaJpaRepository  extends  JpaRepository<Section_ophta, Long> {

	
	@Query(value = "SELECT * FROM section_ophta s  WHERE   s.idsection_ophta = :pidsection_ophta and s.state_of_delete = false" , nativeQuery=true)
	Section_ophta findSection_ophtaById(@Param("pidsection_ophta") Long pidsection_ophta);
	
	@Query(value = "SELECT * FROM section_ophta s  left join maquette_ophta b on s.maquette_ophta_idmaquette=b.idmaquette  WHERE b.state_of_delete = false and   s.maquette_ophta_idmaquette = :pidmaquette  and s.state_of_delete = false" , nativeQuery=true)
	 List<Section_ophta> findSection_ophtaByIdMaquette(@Param("pidmaquette") Long pidmaquette);
	

	

	@Transactional
    @Modifying
    @Query(value ="update section_ophta s set s.name = :pname , s.maquette_ophta_idmaquette = :pmaquette_ophta_idmaquette  "
    		+ "where s.idsection_ophta = :pidsection_ophta", nativeQuery=true)
    void updateSection_ophta(@Param(value = "pidsection_ophta") long pidsection_ophta
    		, @Param(value = "pname") String name
    		, @Param(value = "pmaquette_ophta_idmaquette") Long pmaquette_ophta_idmaquette);
	
	
	@Transactional
    @Modifying
    @Query(value ="update section_ophta s set s.state_of_delete = true   "
    		+ "where s.idsection_ophta = :pidsection_ophta", nativeQuery=true)
    void DeleteupdateSectionState(@Param(value = "pidsection_ophta") long pidsection_ophta
    		);
	
}
