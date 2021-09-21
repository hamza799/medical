package com.arivu.springdatajpamultitenant.saas.web.dto;

import java.util.ArrayList;
import java.util.List;

import com.arivu.springdatajpamultitenant.saas.model.Maquette_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Unite_donnee_ophta;

public class Maquette_ophta_ALLinfo {

	

	
    private Long idmaquette;
	

	private List<Maquette_ophta> maquettename =new ArrayList<Maquette_ophta>()  ;;
	
	private  List<Section_ophta>  section_ophtaByMaq =new ArrayList<Section_ophta>()  ;
	
	  
	private List<List<Unite_donnee_ophta>>  unite_donneBySecByMaq =new ArrayList<List<Unite_donnee_ophta>>();


	public Maquette_ophta_ALLinfo() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Maquette_ophta_ALLinfo(Long idmaquette, List<Maquette_ophta> maquettename,
			List<Section_ophta> section_ophtaByMaq, List<List<Unite_donnee_ophta>> unite_donneBySecByMaq) {
		super();
		this.idmaquette = idmaquette;
		this.maquettename = maquettename;
		this.section_ophtaByMaq = section_ophtaByMaq;
		this.unite_donneBySecByMaq = unite_donneBySecByMaq;
	}


	public Long getIdmaquette() {
		return idmaquette;
	}


	public void setIdmaquette(Long idmaquette) {
		this.idmaquette = idmaquette;
	}


	public List<Maquette_ophta> getMaquettename() {
		return maquettename;
	}


	public void setMaquettename(List<Maquette_ophta> maquettename) {
		this.maquettename = maquettename;
	}


	public List<Section_ophta> getSection_ophtaByMaq() {
		return section_ophtaByMaq;
	}


	public void setSection_ophtaByMaq(List<Section_ophta> section_ophtaByMaq) {
		this.section_ophtaByMaq = section_ophtaByMaq;
	}


	public List<List<Unite_donnee_ophta>> getUnite_donneBySecByMaq() {
		return unite_donneBySecByMaq;
	}


	public void setUnite_donneBySecByMaq(List<List<Unite_donnee_ophta>> unite_donneBySecByMaq) {
		this.unite_donneBySecByMaq = unite_donneBySecByMaq;
	}


	
}
