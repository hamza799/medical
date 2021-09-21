package com.arivu.springdatajpamultitenant.saas.service;


import java.util.List;

import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;
import com.arivu.springdatajpamultitenant.saas.web.dto.Section_ophtaDto;

public interface Section_ophtaService {

	
	
	
	public void Section_ophtaAddsave(Section_ophtaDto section_ophtaDto);
	public void updateSection_ophta(Long pidsection_ophta,String  name,Long  pmaquette_ophta_idmaquette);
	public void DeleteupdateSectionState(Long pidsection_ophta);
	public List<Section_ophta> FindAllSection();
	public  List<Section_ophta>  findSection_ophtaByIdMaquette(Long  pmaquette_ophta_idmaquette);
	public Section_ophta FindSectionByIDSection(Long idsection);
}
