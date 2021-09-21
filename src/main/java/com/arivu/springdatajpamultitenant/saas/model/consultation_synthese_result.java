package com.arivu.springdatajpamultitenant.saas.model;

import java.time.LocalDateTime;

public class consultation_synthese_result {

	
	private LocalDateTime dateconsult;

	private String description;

	public consultation_synthese_result(LocalDateTime dateconsult, String description) {
		super();
		this.dateconsult = dateconsult;
		this.description = description;
	}

	public LocalDateTime getDateconsult() {
		return dateconsult;
	}

	public void setDateconsult(LocalDateTime dateconsult) {
		this.dateconsult = dateconsult;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	
}
