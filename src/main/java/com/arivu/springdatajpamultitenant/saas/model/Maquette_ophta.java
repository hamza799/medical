package com.arivu.springdatajpamultitenant.saas.model;

import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonManagedReference;



@Entity
public class Maquette_ophta {

	
	
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idmaquette;
	

	private String maquettename;
	
	private Boolean stateOfDelete;

	
	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "maquette_ophta")
	 @JsonManagedReference
	 private Collection<Section_ophta> section_ophta;


     



	public Maquette_ophta() {
		super();
		// TODO Auto-generated constructor stub
	}




	public Maquette_ophta(Long idmaquette, String maquettename, Boolean stateOfDelete,
			Collection<Section_ophta> section_ophta) {
		super();
		this.idmaquette = idmaquette;
		this.maquettename = maquettename;
		this.stateOfDelete = stateOfDelete;
		this.section_ophta = section_ophta;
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




	public Collection<Section_ophta> getSection_ophta() {
		return section_ophta;
	}




	public void setSection_ophta(Collection<Section_ophta> section_ophta) {
		this.section_ophta = section_ophta;
	}




	public Boolean getStateOfDelete() {
		return stateOfDelete;
	}




	public void setStateOfDelete(Boolean stateOfDelete) {
		this.stateOfDelete = stateOfDelete;
	}
	 
	
	
	 
}
