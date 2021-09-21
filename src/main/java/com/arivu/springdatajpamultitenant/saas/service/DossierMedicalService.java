package com.arivu.springdatajpamultitenant.saas.service;

import java.io.IOException;
import java.util.List;


import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese;
import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese_result;
import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;
import com.arivu.springdatajpamultitenant.saas.web.dto.DossierMedicalDto;

public interface DossierMedicalService {


	public List<dossier_medical> DossierMedicalfindALL();
	
	public void DossierMedicaleAdd(DossierMedicalDto dossierDto);
	
	public dossier_medical DossierMedicalfindbyid(long id );
	
	public void DossierMedicaleAddSynthese(DossierMedicalDto dossierDto) throws IOException;
	
	public List<consultation_synthese> findsyntheseByIdPatient(long idpatient );
}
