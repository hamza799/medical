package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import com.arivu.springdatajpamultitenant.saas.model.Maquette_ophta;
import com.arivu.springdatajpamultitenant.saas.web.dto.Maquette_ophtaDto;

public interface Maquette_ophtaService {

	
	
	public void Maquette_ophtaAddsave(Maquette_ophtaDto maquette_ophtaDto);
    public void updateMaquette(Long pidmaquette, String maquettename);
    
	
	public void DeleteupdateMaquetteState(Long pidmaquette);
	public Maquette_ophta findmaquette_ohptaByName(String maquettename);
	public List<Maquette_ophta> FindAllMaquette();
	public Maquette_ophta FindMaquetteById(Long idmaq);
}
