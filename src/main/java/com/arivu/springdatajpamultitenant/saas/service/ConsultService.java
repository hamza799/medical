package com.arivu.springdatajpamultitenant.saas.service;

import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese;
import com.arivu.springdatajpamultitenant.saas.web.dto.ConsultationSyntheseDto;

public interface ConsultService {

	
	

	public void ConsultSyntheAdd(ConsultationSyntheseDto ConsultSynthDto);
	  public void deleteSynt(long idp);
	  
	  public consultation_synthese findByIdSynt(long idpsyn);
}
