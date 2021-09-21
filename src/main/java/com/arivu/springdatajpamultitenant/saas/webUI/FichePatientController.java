package com.arivu.springdatajpamultitenant.saas.webUI;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


import com.arivu.springdatajpamultitenant.saas.model.Maquette_ophta;
import com.arivu.springdatajpamultitenant.saas.web.dto.Maquette_ophtaDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.Maquette_ophta_ALLinfo;
import com.arivu.springdatajpamultitenant.saas.web.dto.Unite_donne_ophtaDto;

@Controller
@RequestMapping("/fiche")
public class FichePatientController {

	
	
	
	 
	@GetMapping("/patientfiche")
   public String configuration(Model model ,@PathVariable String tenantId) {
   	
		
		
    //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
  	
	
       return "fichePatient";
   }
	
	
	
	
}
