package com.arivu.springdatajpamultitenant.saas.web.dto;

import java.util.HashMap;
import java.util.List;




import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


public class AllPatientDto {

	
	
	private List<Object[]> result ;

	public AllPatientDto(List<Object[]> result) {
		super();
		this.result = result;
	}

	public AllPatientDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public List<Object[]> getResult() {
		return result;
	}

	public void setResult(List<Object[]> result) {
		this.result = result;
	}
	
	
	
	
	
	
}
