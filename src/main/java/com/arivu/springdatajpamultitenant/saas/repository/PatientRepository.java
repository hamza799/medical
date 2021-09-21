package com.arivu.springdatajpamultitenant.saas.repository;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;
import com.mysql.cj.xdevapi.JsonArray;
import com.zaxxer.hikari.HikariDataSource;

import com.arivu.springdatajpamultitenant.saas.model.ConnexionHikari;
import com.arivu.springdatajpamultitenant.saas.model.Maquette_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Patient2;


@Primary
@Repository
public interface PatientRepository extends JpaRepository<Patient2, Long>{

     
	
	    
	    @Query(value = "SELECT * FROM patient2 c WHERE  c.idonglet = :pidonglet and c.state_of_delete = 0  " , nativeQuery=true)
	    Patient2 findpatientById(@Param("pidonglet") Long pidongZlet);
	    
	    @Query(value = "SELECT * FROM patient2 c where  c.state_of_delete = 0  order by name " , nativeQuery=true)
	    List<Patient2> findAllpatientOrder();
	    
	    
	    @Transactional
	    @Modifying
	    @Query(value ="update patient2 u set u.name = :pname , u.email = :pemail , u.cin = :pcin , u.numtelephone = :pnumtelephone , u.ville = :pville ,  u.adresse = :padresse "
	    		+ "where u.idonglet = :pidonglet", nativeQuery=true)
	    void updatePatient(@Param(value = "pidonglet") long pidonglet
	    		, @Param(value = "padresse") String padresse
	    		, @Param(value = "pcin") String pcin
	    		, @Param(value = "pville") String pville
	    		, @Param(value = "pemail") String pemail
	    		, @Param(value = "pname") String pname
	    		, @Param(value = "pnumtelephone") String pnumtelephone);
	    
	    

		
		
		@Transactional
	    @Modifying
	    @Query(value ="update patient2 m set m.state_of_delete = 1   "
	    		+ "where m.idonglet = :pidonglet", nativeQuery=true)
	    void DeleteupdatePatientState(@Param(value = "pidonglet") long pidmaquette
	    		);
	
		
		
		 @Query(nativeQuery = true,value = "call getAllPatient3")
		 List<String>  findAllpatientStored();

		 
		   @Query(nativeQuery = true,value = ":surname")
			String  dynamicStore( @Param(value = "surname") String surname);

	
		
		   


		
		   
		   
		   
		   
		   
			
		
}
