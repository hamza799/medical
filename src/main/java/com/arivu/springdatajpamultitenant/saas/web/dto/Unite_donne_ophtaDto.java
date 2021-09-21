package com.arivu.springdatajpamultitenant.saas.web.dto;

public class Unite_donne_ophtaDto {

	
    private Long section_ophtaname ;
	
	
	private Long  maquettename;
	private Long id_unite_ophta;
	private String name;
	
	private String[]  unite_donnee_ophta ;

	public Unite_donne_ophtaDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Unite_donne_ophtaDto(Long section_ophtaname, Long maquettename, Long id_unite_ophta, String name,
			String[] unite_donnee_ophta) {
		super();
		this.section_ophtaname = section_ophtaname;
		this.maquettename = maquettename;
		this.id_unite_ophta = id_unite_ophta;
		this.name = name;
		this.unite_donnee_ophta = unite_donnee_ophta;
	}

	public Long getSection_ophtaname() {
		return section_ophtaname;
	}

	public void setSection_ophtaname(Long section_ophtaname) {
		this.section_ophtaname = section_ophtaname;
	}

	public Long getMaquettename() {
		return maquettename;
	}

	public void setMaquettename(Long maquettename) {
		this.maquettename = maquettename;
	}

	public Long getId_unite_ophta() {
		return id_unite_ophta;
	}

	public void setId_unite_ophta(Long id_unite_ophta) {
		this.id_unite_ophta = id_unite_ophta;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String[] getUnite_donnee_ophta() {
		return unite_donnee_ophta;
	}

	public void setUnite_donnee_ophta(String[] unite_donnee_ophta) {
		this.unite_donnee_ophta = unite_donnee_ophta;
	}

	


}
