package com.arivu.springdatajpamultitenant.saas.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;
import com.arivu.springdatajpamultitenant.saas.model.Patient2;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientAddDto;
import com.mysql.cj.xdevapi.JsonArray;




public interface PatientService {

	
   public String dynamicProcedure();
	

    public List<String>  PatientFindAll() throws SQLException, IOException;
	
	public void PatientAddsave(PatientAddDto patientDto);
	
	public List<Patient2> findAllPatient();
	
	public void sendmail(String emailDes , String messageBody , String messageObject,String emailuser, String passwordUser);
	
	 public void deletePatient(long idp);
	 
	public dossier_medical findDossierByID(long patient);
	
	public Patient2 findPatientById(long idp);
	
	public void updatePatient(long pidonglet,String padresse , String pcin, String pville, String pemail , String pname, String pnumtelephone);
}
