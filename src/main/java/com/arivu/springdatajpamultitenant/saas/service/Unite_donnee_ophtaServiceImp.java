package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arivu.springdatajpamultitenant.saas.model.Unite_donnee_ophta;
import com.arivu.springdatajpamultitenant.saas.repository.Section_ophtaJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.Unite_donnee_ophtaJpaRepository;
import com.arivu.springdatajpamultitenant.saas.web.dto.Unite_donne_ophtaDto;

@Service
public class Unite_donnee_ophtaServiceImp  implements Unite_donnee_ophtaService{

	
	
	@Autowired 
	Unite_donnee_ophtaJpaRepository unite_donnee_ophtaJpaRepository;
	
	@Autowired
	Section_ophtaJpaRepository section_ophtaJpaRepository ;
	
	
	@Override
	public void Unite_donnee_ophtaAddsave(Unite_donne_ophtaDto unite_donne_ophtaDto, Long idsection) {
		// TODO Auto-generated method stub
		
		Unite_donnee_ophta unite_donne_ophta = new Unite_donnee_ophta();
		
		
		unite_donne_ophta.setSection_ophta(section_ophtaJpaRepository.findSection_ophtaById(idsection));
		unite_donne_ophta.setName(unite_donne_ophtaDto.getName());
		
		
		unite_donnee_ophtaJpaRepository.save(unite_donne_ophta);
		
	}
	
	
	public void updateUnite_donnee(Long pidunite_donne_ophta,String  name,Long psection_ophta_idsection_ophta)
    {
		unite_donnee_ophtaJpaRepository.updateUnite_donnee(pidunite_donne_ophta, name, psection_ophta_idsection_ophta);
    }
	
	public void DeleteupdateUniteDonneState(Long pidunite_donne_ophta)
    {
		unite_donnee_ophtaJpaRepository.DeleteupdateUniteDonneState(pidunite_donne_ophta);
    }	
	
	
	public  List<Unite_donnee_ophta>  findUniteByIdSection(Long  psection_ophta_idsection)
    {
		return  unite_donnee_ophtaJpaRepository.findUniteByIdSection(psection_ophta_idsection);
    }

	
	public  Unite_donnee_ophta  findUniteByIdunite(Long  puniteid)
    {
		return  unite_donnee_ophtaJpaRepository.findOne(puniteid);
    }

}
