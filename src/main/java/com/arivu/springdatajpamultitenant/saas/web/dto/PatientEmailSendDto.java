package com.arivu.springdatajpamultitenant.saas.web.dto;

public class PatientEmailSendDto {

	

	
	
	private String emailP;
	
	private String objectMes;
	
	private String description;

	private String emailUser;
	
	private String passwordUser;
	
	
	
	public PatientEmailSendDto() {
		super();
		// TODO Auto-generated constructor stub
	}




	public PatientEmailSendDto(String emailP, String objectMes, String description) {
		super();
		this.emailP = emailP;
		this.objectMes = objectMes;
		this.description = description;
	}




	public String getEmailP() {
		return emailP;
	}




	public void setEmailP(String emailP) {
		this.emailP = emailP;
	}




	public String getObjectMes() {
		return objectMes;
	}




	public void setObjectMes(String objectMes) {
		this.objectMes = objectMes;
	}




	public String getDescription() {
		return description;
	}




	public void setDescription(String description) {
		this.description = description;
	}




	public String getEmailUser() {
		return emailUser;
	}




	public void setEmailUser(String emailUser) {
		this.emailUser = emailUser;
	}




	public String getPasswordUser() {
		return passwordUser;
	}




	public void setPasswordUser(String passwordUser) {
		this.passwordUser = passwordUser;
	}
	
	
	
}
