package com.arivu.springdatajpamultitenant.saas.web.dto;

import java.util.List;

public class AllDepenseDto {

	

	private List<Object[]> result ;

	public AllDepenseDto(List<Object[]> result) {
		super();
		this.result = result;
	}

	public AllDepenseDto() {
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
