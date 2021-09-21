package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import com.arivu.springdatajpamultitenant.saas.web.dto.DepenseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.RecetteDto;

public interface RecetteService {

	
	public void recetteaddBypatient(RecetteDto recettedto );
	
	public void depenseaddBypatient(DepenseDto depenseDto);
	
	public List<String> getAllRecette();
	
	public List<String> getAllDepense() ; 
	
	public void  DeleteupdateRecetteState(long idr ) ; 
	
	 public void DeleteupdateDepenseState(long idd);
	 
	 public Integer sumAllRecette() ;

	 public Integer sumAllDepense() ;

}
