package com.arivu.springdatajpamultitenant.saas.web.dto;

public class Section_ophtaDto {

	
    private Long idsection_ophta;
	
	
	
	private String name;

	
	private Long  namemaquette;




	public Section_ophtaDto(Long idsection_ophta, String name, Long namemaquette) {
		super();
		this.idsection_ophta = idsection_ophta;
		this.name = name;
		this.namemaquette = namemaquette;
	}



	public Section_ophtaDto() {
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



	public Long getNamemaquette() {
		return namemaquette;
	}



	public void setNamemaquette(Long namemaquette) {
		this.namemaquette = namemaquette;
	}
	
	
	
	
}
