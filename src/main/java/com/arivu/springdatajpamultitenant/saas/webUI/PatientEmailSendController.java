package com.arivu.springdatajpamultitenant.saas.webUI;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import com.arivu.springdatajpamultitenant.saas.help.JournaleActionUser;
import com.arivu.springdatajpamultitenant.saas.model.User;
import com.arivu.springdatajpamultitenant.saas.service.PatientService;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientAddDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientEmailSendDto;



@Controller
@RequestMapping("/patientsend")
public class PatientEmailSendController {

	
	@Autowired
	private JournaleActionUser journaleActionUser ;

	 @Autowired
	    private PatientService patientService;
	 
	 
	 @ModelAttribute("patientsendform")
	    public PatientEmailSendDto PatientEmailMSendDto() {
	        return new PatientEmailSendDto();
	    }
	 
	 @GetMapping
	    public String ShowPatientSendAdd(Model model) {
		 
	 try {
		 model.addAttribute("listpatient", patientService.findAllPatient());
	    	
	 } catch (Exception e) {
         System.out.println("Something went wrong.");
       }
	        return "redirect:/{tenantId}/";
	    }
	 
	  
	    @PostMapping("/{tenantId}/sendpatientPost")
	    public String registerpatient(@ModelAttribute("patientsendform") PatientEmailSendDto patientsendDto,
	                                      BindingResult result , Model model){

	    try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
//	        System.out.print(ongletDto.getValuesousOnglet()[2]+"aqs"+ongletDto.getValuesousOnglet()[0]+"la "+ongletDto.getValuesousOnglet()[1]+"sd+valeur :"+ongletDto.getName()+"radio"+ongletDto.getRadioSousOnglet());
	        
	   	   patientService.sendmail( patientsendDto.getEmailP() ,  patientsendDto.getDescription() ,  patientsendDto.getObjectMes()
	   			,patientsendDto.getEmailUser(),patientsendDto.getPasswordUser());
	        		 
	        ///ongletService.save(ongletDto);
	   // System.out.print("dd"+ongletService.findAllOnglet().get(3).getSousOnglet().toString());
	       //model.addAttribute("listong", ongletService.findAllOnglet());
		   model.addAttribute("listpatient", patientService.findAllPatient());
		   model.addAttribute("patientform", new PatientAddDto()); 
   	 
   	       model.addAttribute("patientsendform", new PatientEmailSendDto()); 
   	       
   	       
   	       
	    	User user = new User() ;
	      	 Date date = new Date();
	          	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	      	 String msg = " a fait un envoie d'email    "
	  	       		
	  	        		+"  : à l'heure :"+formatter.format(date); 
	      	 
	      	 
	      	 
	      	journaleActionUser.journaleActionUserMethod(msg , "envoie email" , formatter.format(date));
   	 
   	 
	    } catch (Exception e) {
	         System.out.println("Something went wrong.");
	         return "erreurPage";
	       }
        return "redirect:/";
	    }
}
