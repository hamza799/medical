package com.arivu.springdatajpamultitenant.saas.webUI;

import java.io.IOException;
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
import com.arivu.springdatajpamultitenant.saas.repository.DossierMedicalJpaRepository;
import com.arivu.springdatajpamultitenant.saas.service.ConsultService;
import com.arivu.springdatajpamultitenant.saas.service.DossierMedicalService;
import com.arivu.springdatajpamultitenant.saas.service.PatientService;
import com.arivu.springdatajpamultitenant.saas.web.dto.ConsultationSyntheseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DossierMedicalDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientAddDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientEmailSendDto;

@Controller
@RequestMapping("/dossiermedical")
public class DossierMedicalController {
	
	
	@Autowired
	private JournaleActionUser journaleActionUser ;

	 @Autowired
	    private PatientService patientService;
	 
	 @Autowired
	    private DossierMedicalService dossierService;
	 

		@Autowired
	    private DossierMedicalJpaRepository dossierjpaRepository;
	
	 @ModelAttribute("dossierform")
	    public DossierMedicalDto ConsultationnSyntheseDto() {
		 
		 return new DossierMedicalDto();
	    }

	 
	 @GetMapping
	    public String showConsultationSyntheseDto() {
		 ////model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		// model.addAttribute("listpatient", patientService.findAllPatient());
	    	
	        return "redirect:/";
	    }
	 
	 
	 @PostMapping("/registerDossier")
	    public String registerpatient(@ModelAttribute("dossierform") DossierMedicalDto dossierMedicalDto,
	                                      BindingResult result , Model model ){

		 
	 try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
//	        System.out.print(ongletDto.getValuesousOnglet()[2]+"aqs"+ongletDto.getValuesousOnglet()[0]+"la "+ongletDto.getValuesousOnglet()[1]+"sd+valeur :"+ongletDto.getName()+"radio"+ongletDto.getRadioSousOnglet());
	    	
	    	
	    	System.out.println(" add dossier ");
			dossierService.DossierMedicaleAdd(dossierMedicalDto);
			System.out.println(" add dossier end  "+dossierMedicalDto.getAntecedents_allergiques_accidentsallergiquepasse());;       		 
	        ///ongletService.save(ongletDto);
	   // System.out.print("dd"+ongletService.findAllOnglet().get(3).getSousOnglet().toString());
	       //model.addAttribute("listong", ongletService.findAllOnglet());
		  // model.addAttribute("listpatient", patientService.findAllPatient());
		   model.addAttribute("patientform", new PatientAddDto()); 
		   model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	       model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	       model.addAttribute("dossierform", new DossierMedicalDto());
	
	    // à ajouter   model.addAttribute("listdossier",dossierjpaRepository.findAll()); 
	       
	       
	       User user = new User() ;
	       	 Date date = new Date();
	           	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	       	 String msg = " a fait un ajout    d'un dossier medicale  du patient  : "+patientService.findPatientById(dossierMedicalDto.getPatientDossier()).getName()+" "
	   	       		
	   	        		+"  : à l'heure :"+formatter.format(date); 
	       	 
	       	 
	       	 
	       	journaleActionUser.journaleActionUserMethod(msg , "ajout" , formatter.format(date));
	 
	 } catch (Exception e) {
         System.out.println("Something went wrong.");
         return "erreurPage";
       }
     
	        return "redirect:/";
	    }
	
	 @PostMapping("/registerDossierSynthese")
	    public String registerpatientInSynthese(@ModelAttribute("dossierform") DossierMedicalDto dossierMedicalDto,
	                                      BindingResult result , Model model ){

		 
		 try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
//	        System.out.print(ongletDto.getValuesousOnglet()[2]+"aqs"+ongletDto.getValuesousOnglet()[0]+"la "+ongletDto.getValuesousOnglet()[1]+"sd+valeur :"+ongletDto.getName()+"radio"+ongletDto.getRadioSousOnglet());
	    	
			dossierService.DossierMedicaleAddSynthese(dossierMedicalDto);        		 
	        ///ongletService.save(ongletDto);
	   // System.out.print("dd"+ongletService.findAllOnglet().get(3).getSousOnglet().toString());
	       //model.addAttribute("listong", ongletService.findAllOnglet());
		  // model.addAttribute("listpatient", patientService.findAllPatient());
		   model.addAttribute("patientform", new PatientAddDto()); 
		   model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	       model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	       model.addAttribute("dossierform", new DossierMedicalDto());
	
	      // model.addAttribute("listdossier",dossierjpaRepository.findAll()); 
	       
	       
	       User user = new User() ;
	       	 Date date = new Date();
	           	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	       	 String msg = " a fait une modification    d'un dossier medicale  du patient  : "+patientService.findPatientById(dossierMedicalDto.getPatientDossier()).getName()+" "
	   	       		
	   	        		+"  : à l'heure :"+formatter.format(date); 
	       	 
	       	 
	       	 
	       	journaleActionUser.journaleActionUserMethod(msg , "modification" , formatter.format(date));
	 
		 } catch (Exception e) {
	         System.out.println("Something went wrong.");
	         return "erreurPage";
	       }
     
	        return "redirect:/";
	    }
	 
}
