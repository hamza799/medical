package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;
import com.arivu.springdatajpamultitenant.saas.repository.Maquette_ohptaJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.Section_ophtaJpaRepository;
import com.arivu.springdatajpamultitenant.saas.web.dto.Section_ophtaDto;

@Service
public class Section_ophtaServiceImp  implements Section_ophtaService{

	
	
	@Autowired 
	Section_ophtaJpaRepository section_ophtaJpaRepository; 
	
	
	@Autowired 
	Maquette_ohptaJpaRepository maquette_ohptaJpaRepository; 
	
	@Override
	public void Section_ophtaAddsave(Section_ophtaDto section_ophtaDto) {
		// TODO Auto-generated method stub
		
		
		Section_ophta section_ophta  = new Section_ophta();
		
		section_ophta.setMaquette_ophta(maquette_ohptaJpaRepository.findmaquette_ohptaById(section_ophtaDto.getNamemaquette()));
		section_ophta.setName(section_ophtaDto.getName());
		section_ophta.setStateOfDelete(false);
		
		section_ophtaJpaRepository.save(section_ophta);
	}
	
	
	
	public  List<Section_ophta>  findSection_ophtaByIdMaquette(Long  pmaquette_ophta_idmaquette)
    {
		return  section_ophtaJpaRepository.findSection_ophtaByIdMaquette(pmaquette_ophta_idmaquette) ;
    }
	
	public void updateSection_ophta(Long pidsection_ophta,String  name,Long  pmaquette_ophta_idmaquette)
    {
		section_ophtaJpaRepository.updateSection_ophta(pidsection_ophta, name, pmaquette_ophta_idmaquette);
    }

	public void DeleteupdateSectionState(Long pidsection_ophta)
    {
		section_ophtaJpaRepository.DeleteupdateSectionState(pidsection_ophta);
    }
	
	
	public List<Section_ophta> FindAllSection()
    {
		return section_ophtaJpaRepository.findAll();
    }
	
	public Section_ophta FindSectionByIDSection(Long idsection)
    {
		return section_ophtaJpaRepository.findOne(idsection);
    }
	
	
}
