package com.arivu.springdatajpamultitenant.saas.web.dto;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;

public class Maquette_ophtaDto {

	
	
    private Long idmaquette;
	

	private String maquettename;
	
	private String[]  section_ophta ;


	




	public Maquette_ophtaDto(Long idmaquette, String maquettename,String[] section_ophta) {
		super();
		this.idmaquette = idmaquette;
		this.maquettename = maquettename;
		this.section_ophta = section_ophta;
	}


	public Maquette_ophtaDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Long getIdmaquette() {
		return idmaquette;
	}


	public void setIdmaquette(Long idmaquette) {
		this.idmaquette = idmaquette;
	}


	public String getMaquettename() {
		return maquettename;
	}


	public void setMaquettename(String maquettename) {
		this.maquettename = maquettename;
	}


	public String[] getSection_ophta() {
		return section_ophta;
	}


	public void setSection_ophta( String[] section_ophta) {
		this.section_ophta = section_ophta;
	}


	
	
}
