package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arivu.springdatajpamultitenant.saas.model.Maquette_ophta;
import com.arivu.springdatajpamultitenant.saas.repository.Maquette_ohptaJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.Section_ophtaJpaRepository;
import com.arivu.springdatajpamultitenant.saas.web.dto.Maquette_ophtaDto;

@Service
public class Maquette_ophtaServiceImp  implements Maquette_ophtaService{

	
	
	
	
   @Autowired
   Maquette_ohptaJpaRepository maquette_ohptaJpaRepository ;
	
   
   public Maquette_ophta  findmaquette_ohptaByName(String pmaquettename)
   {
		return maquette_ohptaJpaRepository.findmaquette_ohptaByName(pmaquettename);
   }
	
	@Override
	public void Maquette_ophtaAddsave(Maquette_ophtaDto maquette_ophtaDto) {
		// TODO Auto-generated method stub
		
		Maquette_ophta maquette_ophta = new Maquette_ophta();
		
		maquette_ophta.setMaquettename(maquette_ophtaDto.getMaquettename());
		maquette_ophta.setStateOfDelete(false);
		
		maquette_ohptaJpaRepository.save(maquette_ophta);
	}
	
	
	
	public void updateMaquette(Long pidmaquette, String maquettename)
    {
		maquette_ohptaJpaRepository.updateMaquette(pidmaquette, maquettename);

    }
	
	
	public void DeleteupdateMaquetteState(Long pidmaquette)
    {
		maquette_ohptaJpaRepository.DeleteupdateMaquetteState(pidmaquette);

    }
	
	
	public List<Maquette_ophta> FindAllMaquette()
    {
		return maquette_ohptaJpaRepository.findAllDeleteStatus();

    }
	

	public Maquette_ophta FindMaquetteById(Long idmaq)
    {
		return maquette_ohptaJpaRepository.findOne(idmaq);

    }
}