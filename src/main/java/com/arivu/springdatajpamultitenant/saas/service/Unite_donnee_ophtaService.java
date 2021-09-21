package com.arivu.springdatajpamultitenant.saas.service;


import java.util.List;

import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Unite_donnee_ophta;
import com.arivu.springdatajpamultitenant.saas.web.dto.Unite_donne_ophtaDto;

public interface Unite_donnee_ophtaService {


	
	
	public void updateUnite_donnee(Long pidunite_donne_ophta,String  name,Long psection_ophta_idsection_ophta);
	
	public void DeleteupdateUniteDonneState(Long pidunite_donne_ophta);


	void Unite_donnee_ophtaAddsave(Unite_donne_ophtaDto unite_donne_ophtaDto, Long idsection);
	
	public  List<Unite_donnee_ophta>  findUniteByIdSection(Long  psection_ophta_idsection);
	
	public  Unite_donnee_ophta  findUniteByIdunite(Long  puniteid);
  
}
