package com.arivu.springdatajpamultitenant.saas.service;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;

import com.arivu.springdatajpamultitenant.saas.model.Patient2;
import com.arivu.springdatajpamultitenant.saas.repository.DossierMedicalJpaRepository;

import com.arivu.springdatajpamultitenant.saas.repository.PatientRepository;
import com.arivu.springdatajpamultitenant.saas.repository.PatientRepositoryImp;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientAddDto;
import com.mysql.cj.xdevapi.JsonArray;






@Service
public class PatientServiceImp implements PatientService {


	 
     
   PatientRepositoryImp patientRepositoryImp  = new PatientRepositoryImp(); 
   	
   	@Value("${spring.datasource.password}") String password;
   	
   	
   	

	
   	
   	

	
	@Autowired
    private PatientRepository patient2Repository;
	
	@Autowired
	private DossierMedicalJpaRepository dossierMedicalJpaRepository;
	
	
	
	/*
	 * public String dynamicProcedure() { try{ return
	 * patient2Repository.GetQueryValueDao("test", null); } catch (Exception e) { //
	 * TODO Auto-generated catch block e.printStackTrace(); } }
	 */
	
	
	
	 public Patient2 findPatientById(long idp)
	    {
	    	return patient2Repository.findpatientById(idp);
	    }
public List<Patient2> findAllPatient(){
	
        return patient2Repository.findAllpatientOrder();
    }

    public void deletePatient(long idp)
    {
    	patient2Repository.DeleteupdatePatientState(idp);
    }
    
    public void updatePatient(long pidonglet,String padresse , String pcin, String pville, String pemail , String pname, String pnumtelephone)
    {
    	patient2Repository.updatePatient(pidonglet, padresse, pcin, pville, pemail, pname, pnumtelephone);
    }


public dossier_medical findDossierByID(long patient){
    
	long id = patient;
	dossier_medical  r =  dossierMedicalJpaRepository.finddossierById(id)  ;
    return r ;
}



public void PatientAddsave(PatientAddDto patientDto)
{
	
	Patient2 patientadd = new Patient2();
	
	patientadd.setName(patientDto.getName());
	patientadd.setEmail(patientDto.getEmail());
	patientadd.setVille(patientDto.getVille());
	patientadd.setNumtelephone(patientDto.getNumtelephone());
	patientadd.setAdresse(patientDto.getAdresse());
	patientadd.setCin(patientDto.getCin());
	
	
	
	patient2Repository.save(patientadd);
}



public List<String> PatientFindAll() throws SQLException, IOException
{
	/*
	 * String value = "call test();"; MultitenantcyMasterDatasourceEntity
	 * infodatabase =
	 * multitenantcyMasterDatasourceEntityJpaRepository.findIdDataBaseStored(
	 * tenantContext.getCurrentTenant());
	 * System.out.println(infodatabase.getDataSourcePassword()
	 * +"result info data base just do it and god opened it : "+infodatabase.
	 * getDataSourceUserName());
	 * 
	 * List<Object> xparametreProcedure = new ArrayList<Object>(); Object id = 5 ;
	 * xparametreProcedure.add(id);
	 */
	return patient2Repository.findAllpatientStored();
	
}



public void sendmail(String emailDes , String messageBody , String messageObject, String emailUser, String passwordUser) {
	   Properties props = new Properties();
	   props.put("mail.imaps.ssl.trust", "*");
	   props.put("mail.smtp.ssl.trust", "*");
	   props.put("mail.smtp.auth", "true");
	   props.put("mail.smtp.starttls.enable", "true");
	   props.put("mail.smtp.host", "smtp.gmail.com");
	   props.put("mail.smtp.port", "587");
	   
	   Session session = Session.getInstance(props, new javax.mail.Authenticator() {
	      protected PasswordAuthentication getPasswordAuthentication() {
	         return new PasswordAuthentication(emailUser, passwordUser);
	      }
	   });
	   Message msg = new MimeMessage(session);
	   try {
		msg.setFrom(new InternetAddress(emailUser, false));
	

	   msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailDes));
	   msg.setSubject(messageObject);
	   msg.setContent(messageObject, "text/html");
	   msg.setSentDate(new Date());

	   MimeBodyPart messageBodyPart = new MimeBodyPart();
	   messageBodyPart.setContent(messageBody, "text/html");

	   Multipart multipart = new MimeMultipart();
	   multipart.addBodyPart(messageBodyPart);
	   //MimeBodyPart attachPart = new MimeBodyPart();

	   //attachPart.attachFile("/var/tmp/image19.png");
	  // multipart.addBodyPart(attachPart);
	   msg.setContent(multipart);
	   Transport.send(msg);   
	   } catch (javax.mail.MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
@Override
public String dynamicProcedure() {
	// TODO Auto-generated method stub
	return null;
}
}
