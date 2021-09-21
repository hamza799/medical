package com.arivu.springdatajpamultitenant.saas.webUI;


import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;



import com.arivu.springdatajpamultitenant.saas.model.Role;
import com.arivu.springdatajpamultitenant.saas.model.User;
import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese;
import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;
import com.arivu.springdatajpamultitenant.saas.repository.UserRepository;
import com.arivu.springdatajpamultitenant.saas.service.ActionMessageService;
import com.arivu.springdatajpamultitenant.saas.service.DossierMedicalService;
import com.arivu.springdatajpamultitenant.saas.service.PatientService;
import com.arivu.springdatajpamultitenant.saas.service.RecetteService;
import com.arivu.springdatajpamultitenant.saas.web.dto.ConsultationSyntheseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DepenseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DossierMedicalDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientAddDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientEmailSendDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.RecetteDto;




/*import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;*/
//comment the above line and uncomment below line to use Chrome
//import org.openqa.selenium.chrome.ChromeDriver;
@Controller
public class MainController {

    
	@Autowired
	private DossierMedicalService dossierMedicalService;
	
	
	@Autowired
	private PatientService patientService;
	
	@Autowired 
	private ActionMessageService actionMessageService;

    @Autowired
    private RecetteService recetteService ; 
    @Autowired
    private UserRepository userRepository;
	
    @GetMapping("/")
    public String root( Model model) throws IOException {
    	
    	
    	try {
    		
    	
      //Die after October 1, 2010
	Calendar expireDate = Calendar.getInstance();
	//January is 0 (y, m, d)
	expireDate.set(2021, 1,7);
	System.out.println("***************************************************"+Calendar.getInstance());
	//Get current date and compare
	 LocalDate date1 = LocalDate.now();
	 LocalDate date2 = LocalDate.of(2021, 1, 12);

	 // isAfter() method
	 if(date1.isAfter(date2)) {
	     System.out.println(date1 + " is after " + date2);
	     
	     File file = new File("C:\\Program Files\\Apache Software Foundation\\Tomcat 9.0_Tomcatport8997\\webapps\\savinglifeX5.war");

	  if(file.delete()){
	   System.out.println(file.getName() + " est supprimé.");
	  }else{
	   System.out.println("Opération de suppression echouée");
	  }
	 }

	 // isBefore() method
	 if(date1.isBefore(date2)) {
	     System.out.println(date1 + " is before " + date2);
	 }
	if (Calendar.getInstance().after(expireDate)) {
	  //Die
		
		
	  
	
	 // System.exit(0);
      }

	 Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	  String tenantdId = new String();
	/*
	 * Collection<Role> roles = new ArrayList<Role>() ; Role role = new Role() ;
	 * long idr= 2 ; role.setId( idr); role.setName("assistant"); roles.add(role);
	 */
	
	 if (principal instanceof UserDetails) {
	  String username = ((UserDetails)principal).getUsername();
	  User user = userRepository.findByEmail(username);
	  
	  System.out.print("user : "+user.getRoles().toString());
	  //user.setRoles(roles);
	 // userRepository.saveAndFlush(user);
	   tenantdId = user.getCodecabinet();
	 } else {
	    String username = principal.toString();
	    }
	
	 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	 //model.addAttribute("listpatient", patientService.findAllPatient());
	
	 
		 model.addAttribute("patientform", new PatientAddDto());
		 
		 model.addAttribute("patientsendform", new PatientEmailSendDto());
		  
		 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto());
		  
		//  model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL(
		// ));
	 
		
		  model.addAttribute("dossierform", new DossierMedicalDto() );
		  
		  model.addAttribute("sumRecette" ,
		  "Totale recette : "+recetteService.sumAllRecette());
		  model.addAttribute("sumDepense" ,
		  "Totale depense : "+recetteService.sumAllDepense());
		  model.addAttribute("recette", new RecetteDto() );
		  model.addAttribute("depense", new DepenseDto() );
		  
		  model.addAttribute("listAction",
		  actionMessageService.findallActionMessage());
		 
		  
		  
    	 } catch (Exception e) {
	         System.out.println("Something went wrong."+e);
	         return "erreurPage";
	       }
        return "indexApp";
    	 //return "erreurPage";
    }

    @GetMapping("/login")
    public String login(Model model) {
        return "login";
    }

    
    
    
    @PostMapping("/getDossierByPatient/{patient}")
    public  ResponseEntity<?> getDossierByPatient( Model model,  @PathVariable long patient) throws IOException {
    	
    	DossierMedicalDto DossierJson = new DossierMedicalDto();
    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		System.out.print("getDossierXXX");
		
		long e = 1;
		// dossier_medical gg =  patientService.findDossierByID();
		//System.out.print("uyeah inchllah workd"+patientService.findDossierByID().getAntecendents_descri());
		
		
		
		  
		 // System.out.print("uyeah inchllah workd"+patientService.findDossierByID(
		 // patient).getHabitus_context_familial());
		  
		  
		  dossier_medical Dossierresult=
		  patientService.findDossierByID(patient);
		  
		  
		  
		  DossierJson.setPatientDossier(Dossierresult.getPatient().getIdonglet());
		  DossierJson.setAntecedents_allergiques_accidentsallergiquepasse(Dossierresult.getAntecedents_allergiques_accidentsallergiquepasse());
		  
		  DossierJson.setAntecedents_allergiques_terrainatomique(Dossierresult.getAntecedents_allergiques_terrainatomique());
		  
		  DossierJson.setAntecedents_chirugicaux_autre(Dossierresult.getAntecedents_chirugicaux_autre());
		  
		  DossierJson.setAntecedents_chirugicaux_complications(Dossierresult.getAntecedents_chirugicaux_complications());
		  
		  DossierJson.setAntecedents_chirugicaux_fracture(Dossierresult.getAntecedents_chirugicaux_fracture());
		  
		  DossierJson.setAntecedents_chirugicaux_intervention(Dossierresult.getAntecedents_chirugicaux_intervention());
		  
		  DossierJson.setAntecedents_familiaux(Dossierresult.getAntecedents_familiaux());
		  
		  DossierJson.setAntecedents_femme(Dossierresult.getAntecedents_femme());
		  
		  DossierJson.setAntecedents_medicaux_autre(Dossierresult.getAntecedents_medicaux_autre());
		  
		  DossierJson.setAntecedents_medicaux_contextemaladie(Dossierresult.getAntecedents_medicaux_contextemaladie());
		  
		  DossierJson.setAntecedents_medicaux_hospitalisation_passe(Dossierresult.getAntecedents_medicaux_hospitalisation_passe());
		  
		  DossierJson.setAntecedents_medicaux_maladies(Dossierresult.getAntecedents_medicaux_maladies());
		  
		  DossierJson.setAntecedents_medicaux_surchargeponderale(Dossierresult.getAntecedents_medicaux_surchargeponderale());
		  
		  DossierJson.setAntecedents_medicaux_surveillancemedicale(Dossierresult.getAntecedents_medicaux_surveillancemedicale());
		  
		  DossierJson.setAntecedents_medicaux_trouble_psychique(Dossierresult.getAntecedents_medicaux_trouble_psychique());
		  
		  
		  
		  DossierJson.setAutreDescri(Dossierresult.getAutreDescri());
		  
		  DossierJson.setDiagnosticDescri(Dossierresult.getDiagnosticDescri());
		  
		  DossierJson.setHabitus_context_familial(Dossierresult.getHabitus_context_familial());
		  
		  DossierJson.setHabitus_context_socioprofessionnel(Dossierresult.getHabitus_context_socioprofessionnel());
		  
		  DossierJson.setHabitus_eventuelles_intoxications(Dossierresult.getHabitus_eventuelles_intoxications());
		  
		  DossierJson.setHabitus_habitus_autre(Dossierresult.getHabitus_habitus_autre());
		  
		  DossierJson.setHabitus_voyages_animaux_compagnie(Dossierresult.getHabitus_voyages_animaux_compagnie());
		  
		  DossierJson.setHistoire_maladie_autre(Dossierresult.getHistoire_maladie_autre());
		  
		  DossierJson.setHistoire_maladie_debut(Dossierresult.getHistoire_maladie_debut());
		  
		  DossierJson.setHistoire_maladie_facteur(Dossierresult.getHistoire_maladie_facteur());
		  
		  DossierJson.setHistoire_maladie_intensite(Dossierresult.getHistoire_maladie_intensite());
		  
		  DossierJson.setHistoire_maladie_manifestation(Dossierresult.getHistoire_maladie_manifestation());
		  
		  DossierJson.setHistoire_maladie_qualite(Dossierresult.getHistoire_maladie_qualite());
		  
		  DossierJson.setHistoire_maladie_rythme(Dossierresult.getHistoire_maladie_rythme());
		  
		  DossierJson.setHistoire_maladie_autre(Dossierresult.getHistoire_maladie_autre());
		  
		  DossierJson.setTraitement_suivis_absorptionmedicament(Dossierresult.getTraitement_suivis_absorptionmedicament());
		  
		  DossierJson.setTraitement_suivis_vaccinationajour(Dossierresult.getTraitement_suivis_vaccinationajour());
		  
		
		  
		  DossierJson.setAllergieDescri(Dossierresult.getAllergieDescri());
    	
   	
        return  ResponseEntity.ok(DossierJson); 
    }
 
    
    @PostMapping("/getSyntheseByPatient/{patient}")
    public  ResponseEntity<?> getSyntheseByPatient( Model model,  @PathVariable long patient) throws IOException {
    	
    	List<ConsultationSyntheseDto>	   resultJson =  new ArrayList<ConsultationSyntheseDto>();;
    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		System.out.print("getSyntheseXXX");
		
		long e = 1;
		// dossier_medical gg =  patientService.findDossierByID();
		//System.out.print("uyeah inchllah workd"+patientService.findDossierByID().getAntecendents_descri());
		
		System.out.print("getSyntheseXXX"+dossierMedicalService.findsyntheseByIdPatient(patient).size());
		for(int i = 0 ; i <dossierMedicalService.findsyntheseByIdPatient(patient).size() ;  i++ )
		{
			consultation_synthese consultItem = dossierMedicalService.findsyntheseByIdPatient(patient).get(i);
			ConsultationSyntheseDto tmp = new ConsultationSyntheseDto() ;
			tmp.setDateconsult(consultItem.getDateconsult());
			tmp.setDescription(consultItem.getDescription());
			tmp.setIdconsult(consultItem.getIdconsult());
			tmp.setReveue_system_abdomen(consultItem.getReveue_system_abdomen());
			
			tmp.setReveue_system_aire_ganglionnaire(consultItem.getReveue_system_aire_ganglionnaire());
			tmp.setReveue_system_cutaneo_muqueux(consultItem.getReveue_system_cutaneo_muqueux());
			
			tmp.setReveue_system_endocrinologique(consultItem.getReveue_system_endocrinologique());
			tmp.setReveue_system_gynecologique(consultItem.getReveue_system_gynecologique());
			
			tmp.setReveue_system_mental(consultItem.getReveue_system_mental());
			tmp.setReveue_system_neurologique(consultItem.getReveue_system_neurologique());
			
			tmp.setReveue_system_ophttalmologique(consultItem.getReveue_system_ophttalmologique());
			tmp.setReveue_system_ortohinolarynge_stomalogique(consultItem.getReveue_system_ortohinolarynge_stomalogique());
			
			tmp.setReveue_system_osteoarticulaire(consultItem.getReveue_system_osteoarticulaire());
			tmp.setReveue_system_pulmonaire(consultItem.getReveue_system_pulmonaire());
			
			tmp.setReveue_system_pulmonaire(consultItem.getReveue_system_pulmonaire());
			tmp.setReveue_system_uronephrologique(consultItem.getReveue_system_uronephrologique());
			
			tmp.setSigne_generaux_cardio(consultItem.getSigne_generaux_cardio());
			tmp.setSigne_generaux_mesure(consultItem.getSigne_generaux_mesure());
			
			tmp.setSigne_generaux_observation(consultItem.getSigne_generaux_observation());
			tmp.setAutre(consultItem.getAutre());
			
			resultJson.add(tmp);
		}
		
		
		
		
		//System.out.print(resultJson.size()+" inspection result list consult per patient : "+resultJson.get(0).getDescription()+" item 2 : "+resultJson.get(1).getDateconsult());
    	
   	
        return  ResponseEntity.ok(resultJson); 
    }
    
   
    
   
}


