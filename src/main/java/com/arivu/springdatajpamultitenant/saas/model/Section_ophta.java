package com.arivu.springdatajpamultitenant.saas.model;

import java.time.LocalDateTime;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Section_ophta {

	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private Long idsection_ophta;
	
	
	
	private String name;
	

	private Boolean stateOfDelete;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Maquette_ophta maquette_ophta;

	@OneToMany(cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            mappedBy = "section_ophta")
    @JsonManagedReference
     private Collection<Unite_donnee_ophta> unite_donne_ophta;

    
     



	public Section_ophta(Long idsection_ophta, String name, Boolean stateOfDelete, Maquette_ophta maquette_ophta,
			Collection<Unite_donnee_ophta> unite_donne_ophta) {
		super();
		this.idsection_ophta = idsection_ophta;
		this.name = name;
		this.stateOfDelete = stateOfDelete;
		this.maquette_ophta = maquette_ophta;
		this.unite_donne_ophta = unite_donne_ophta;
	}



	public Section_ophta() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Long getIdsection_ophta() {
		return idsection_ophta;
	}



	public void setIdsection_ophta(Long idsection_ophta) {
		this.idsection_ophta = idsection_ophta;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public Maquette_ophta getMaquette_ophta() {
		return maquette_ophta;
	}



	public void setMaquette_ophta(Maquette_ophta maquette_ophta) {
		this.maquette_ophta = maquette_ophta;
	}



	public Collection<Unite_donnee_ophta> getUnite_donne_ophta() {
		return unite_donne_ophta;
	}



	public void setUnite_donne_ophta(Collection<Unite_donnee_ophta> unite_donne_ophta) {
		this.unite_donne_ophta = unite_donne_ophta;
	}



	public Boolean getStateOfDelete() {
		return stateOfDelete;
	}



	public void setStateOfDelete(Boolean stateOfDelete) {
		this.stateOfDelete = stateOfDelete;
	}
	
	
	
}
