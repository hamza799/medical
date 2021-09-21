package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arivu.springdatajpamultitenant.saas.model.Depense;
import com.arivu.springdatajpamultitenant.saas.model.Recette;
import com.arivu.springdatajpamultitenant.saas.repository.DepenseJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.PatientRepository;
import com.arivu.springdatajpamultitenant.saas.repository.RecetteJpaRepository;
import com.arivu.springdatajpamultitenant.saas.web.dto.DepenseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.RecetteDto;

@Service
public class RecetteServiceImp implements RecetteService {
	

	@Autowired
    private PatientRepository patientRepository;
	
	@Autowired
	private RecetteJpaRepository recetteJpaRepository ; 
	
	
	@Autowired
	private DepenseJpaRepository depenseJpaRepository ; 
	
	
	public void recetteaddBypatient(RecetteDto recettedto )
	{
		Recette rect = new Recette();
		System.out.print("hamza "+recettedto.getLocalDateTimerecette());
		//rect.setId(patientRepository.findpatientById(recettedto.getPatientrecette()).getIdonglet());
		rect.setModepaiement(recettedto.getModepaiement());
		rect.setRemarque(recettedto.getRemarque());
		rect.setTarifConsultation(recettedto.getTarifConsultation());
		rect.setPatient(patientRepository.findpatientById(recettedto.getPatientrecette()));
		rect.setLocalDateTime(recettedto.getLocalDateTimerecette());

		recetteJpaRepository.save(rect);
	}
	
	public void depenseaddBypatient(DepenseDto depenseDto)
	{
		Depense depense = new Depense();
		
		
		depense.setDepenseLocalDateTime(depenseDto.getDepenseLocalDateTime());
		depense.setMontant(depenseDto.getMontant());
		depense.setMotifdepense(depenseDto.getMotifdepense());
		depense.setRemarqueDepense(depenseDto.getRemarqueDepense());
		depense.setPatient(patientRepository.findpatientById(depenseDto.getPatientDepense()));
		depenseJpaRepository.save(depense);
	
	}
	
	public List<String> getAllRecette()
	{
		return recetteJpaRepository.findAllRecetteStored(); 
	}
	
	public List<String> getAllDepense()
	{
		return recetteJpaRepository.findAllDepenseStored(); 
	}
	
	 public void DeleteupdateRecetteState(long idr ) 
	 {
		 recetteJpaRepository.DeleteupdateRecetteState(idr);	
     }
	
	 
	 public void DeleteupdateDepenseState(long idd)
	 {
		 depenseJpaRepository.DeleteupdateRecetteState(idd);
	 }
	 
	 public Integer sumAllRecette() 
	 {
		return  recetteJpaRepository.sumAllRecette();	
     }
	 
	 public Integer sumAllDepense() 
	 {
		return  recetteJpaRepository.sumAllDepense();	
     }

}
