package com.arivu.springdatajpamultitenant.saas.model;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;



@Entity
public class Unite_donnee_ophta {

	
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private Long idunite_donne_ophta;
	
	private String name;
	
	private Boolean stateOfDelete;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Section_ophta section_ophta;


    



	public Unite_donnee_ophta() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Unite_donnee_ophta(Long idunite_donne_ophta, String name, Boolean stateOfDelete,
			Section_ophta section_ophta) {
		super();
		this.idunite_donne_ophta = idunite_donne_ophta;
		this.name = name;
		this.stateOfDelete = stateOfDelete;
		this.section_ophta = section_ophta;
	}



	public Long getIdunite_donne_ophta() {
		return idunite_donne_ophta;
	}



	public void setIdunite_donne_ophta(Long idunite_donne_ophta) {
		this.idunite_donne_ophta = idunite_donne_ophta;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public Section_ophta getSection_ophta() {
		return section_ophta;
	}



	public void setSection_ophta(Section_ophta section_ophta) {
		this.section_ophta = section_ophta;
	}



	public Boolean getStateOfDelete() {
		return stateOfDelete;
	}



	public void setStateOfDelete(Boolean stateOfDelete) {
		this.stateOfDelete = stateOfDelete;
	}

	
	

}
