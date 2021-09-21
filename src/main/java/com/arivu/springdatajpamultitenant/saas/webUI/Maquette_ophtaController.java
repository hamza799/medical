package com.arivu.springdatajpamultitenant.saas.webUI;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;



import com.arivu.springdatajpamultitenant.saas.help.JournaleActionUser;
import com.arivu.springdatajpamultitenant.saas.model.Maquette_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Section_ophta;
import com.arivu.springdatajpamultitenant.saas.model.Unite_donnee_ophta;
import com.arivu.springdatajpamultitenant.saas.model.User;
import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;
import com.arivu.springdatajpamultitenant.saas.repository.UserRepository;
import com.arivu.springdatajpamultitenant.saas.service.DossierMedicalService;
import com.arivu.springdatajpamultitenant.saas.service.Maquette_ophtaService;
import com.arivu.springdatajpamultitenant.saas.service.PatientService;
import com.arivu.springdatajpamultitenant.saas.service.Section_ophtaService;
import com.arivu.springdatajpamultitenant.saas.service.Unite_donnee_ophtaService;
import com.arivu.springdatajpamultitenant.saas.web.dto.ConsultationSyntheseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DossierMedicalDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.Maquette_ophtaDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.Maquette_ophta_ALLinfo;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientAddDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientEmailSendDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.Section_ophtaDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.Unite_donne_ophtaDto;

@Controller
@RequestMapping("/maquette")
public class Maquette_ophtaController {
	@Autowired
	private DossierMedicalService dossierMedicalService;
	
	
	
	

	
	@Autowired
	private PatientService patientService;
	
	@Autowired 
	private JournaleActionUser journaleActionUser  ;
	
	@Autowired 
	Maquette_ophtaService maquette_ophtaService;
	
	
	@Autowired
	Section_ophtaService section_ophtaService;
	
	@Autowired
	Unite_donnee_ophtaService unite_donnee_ophtaService;
	
	
	 @ModelAttribute("AddmaquetteDto")
	    public Maquette_ophtaDto maquetteAddDtok() {
	        return new Maquette_ophtaDto();
	    }
	 @ModelAttribute("AdduniteDonneDto")
	    public Unite_donne_ophtaDto Unite_donne_ophtaDto() {
	        return new Unite_donne_ophtaDto();
	    }

	
	 
	@GetMapping("/configuration")
    public String configuration(Model model ) {
    	
		Maquette_ophta_ALLinfo Itemaquette_ophta_ALLinfo = new Maquette_ophta_ALLinfo();
		List<Maquette_ophta_ALLinfo>	   listAllMaquette_ophta =  new ArrayList<Maquette_ophta_ALLinfo>();;
		List<Maquette_ophta>	   listMaquette_ophta =  new ArrayList<Maquette_ophta>();;
		listMaquette_ophta=maquette_ophtaService.FindAllMaquette();
		
		Itemaquette_ophta_ALLinfo.setMaquettename(listMaquette_ophta);
		System.out.print("xxxxxxxxxxxxxxxxxxxxxxxx555542424222xx5xxxxx"+Itemaquette_ophta_ALLinfo.getMaquettename().get(0).getMaquettename());
		  
		Maquette_ophtaDto listMaquetteItem = new Maquette_ophtaDto();
		/*
		 * for(int i =0 ; i<maquette_ophtaService.FindAllMaquette().size() ;i++) {
		 * 
		 * listMaquetteItem.setIdmaquette(listMaquette_ophta.get(i).getIdmaquette());
		 * listMaquetteItem.setMaquettename(listMaquette_ophta.get(i).getMaquettename())
		 * ; String[] listsectionofMaquette =
		 * section_ophtaService.findSection_ophtaByIdMaquette(listMaquette_ophta.get(i).
		 * getIdmaquette());
		 * 
		 * listMaquetteItem.setSection_ophta(listsectionofMaquette); }
		 */
		 
		/*
		 * for(int i = 0 ; i <listMaquette_ophta.size() ; i++) {
		 * 
		 * List<List<Unite_donnee_ophta>> ItemAllunitedonneBySection =new
		 * ArrayList<List<Unite_donnee_ophta>>(); List<Section_ophta> Itemsection =new
		 * ArrayList<Section_ophta>(); Itemsection =
		 * section_ophtaService.findSection_ophtaByIdMaquette(listMaquette_ophta.get(i).
		 * getIdmaquette());
		 * 
		 * String[] section_ophtaByMaq = null ; for(int j = 0 ; j< Itemsection.size() ;
		 * j++) { List<Unite_donnee_ophta> tmpUnit = new
		 * ArrayList<Unite_donnee_ophta>(); tmpUnit =
		 * unite_donnee_ophtaService.findUniteByIdSection(Itemsection.get(j).
		 * getIdsection_ophta()); ItemAllunitedonneBySection.add(tmpUnit); }
		 * Itemaquette_ophta_ALLinfo.setUnite_donneBySecByMaq(ItemAllunitedonneBySection
		 * ); Itemaquette_ophta_ALLinfo.setSection_ophtaByMaq(Itemsection);
		 * 
		 * 
		 * } listAllMaquette_ophta.add(Itemaquette_ophta_ALLinfo);
		 */

		
     //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
   	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
   	model.addAttribute("AdduniteDonneDto", new Unite_donne_ophtaDto()); 
   	 model.addAttribute("listmaquette", listMaquette_ophta);
 	// model.addAttribute("listAllMaquette_ophtaInfo", listAllMaquette_ophta);
   	// model.addAttribute("listsection", section_ophtaService.FindAllSection());
        return "maquetteophta";
    }
	
	 @PostMapping("/test")
	    public String testMaquette( Model model ,@ModelAttribute("AddmaquetteDto") Maquette_ophtaDto maquette_ophtaDto,
                BindingResult result )
	    {
	    	
	    	//try {
		  String[] arraySection = maquette_ophtaDto.getSection_ophta();
		   System.out.println("okeyAAAAAAAAA//****."+arraySection[0]);
	    	//	Maquette_ophtaDto maquette_ophtaDto = new Maquette_ophtaDto();
	    		//Section_ophtaDto section_ophtaDto = new Section_ophtaDto();
	    		//Unite_donne_ophtaDto unite_donne_ophtaDto = new Unite_donne_ophtaDto();

	    		
	    		//Long idm = (long) 1;
	    		//maquette_ophtaDto.setIdmaquette(idm);
		       maquette_ophtaDto.setMaquettename(maquette_ophtaDto.getMaquettename()); 
	    		//maquette_ophtaService.updateMaquette(idm, "maquettetuodateinchllah");
		       
		       

	    		maquette_ophtaService.Maquette_ophtaAddsave(maquette_ophtaDto);
		       
		   	for(int i = 0 ; i < maquette_ophtaDto.getSection_ophta().length ;i++)
    		{
    		
    		
		   		Section_ophtaDto  tmp = new Section_ophtaDto();
    			 tmp.setName(maquette_ophtaDto.getSection_ophta()[i]);
    			 tmp.setNamemaquette(maquette_ophtaService.findmaquette_ohptaByName(maquette_ophtaDto.getMaquettename()).getIdmaquette());
    			 section_ophtaService.Section_ophtaAddsave(tmp);
    		}
    		
		       
		       
	    		
	    		
	    		
	    		//section_ophtaDto.setIdsection_ophta(idm); section_ophtaDto.setName("dose");section_ophtaDto.setNamemaquette(idm);
	    		//section_ophtaService.updateSection_ophta(idm, "javaupdateMaquette", (long )2 );
				/*
				 * System.out.println("size//****."+maquette_ophtaDto.getSection_ophta().length)
				 * ; for(int i = 0 ; i < maquette_ophtaDto.getSection_ophta().length ;i++) {
				 * 
				 * Maquette_ophta maquette_ophta = new Maquette_ophta(); maquette_ophta =
				 * maquette_ophtaService.findmaquette_ohptaByName(maquette_ophtaDto.
				 * getMaquettename());
				 * System.out.println("okey//****."+maquette_ophta.getIdmaquette());
				 * Section_ophtaDto section_ophtaDto = new Section_ophtaDto();
				 * section_ophtaDto.setNamemaquette(maquette_ophta.getIdmaquette());
				 * section_ophtaDto.setName(maquette_ophtaDto.getSection_ophta()[i]);
				 * section_ophtaService.Section_ophtaAddsave(section_ophtaDto); }
				 */
	    		
	    		
	    		//unite_donne_ophtaDto.setIdsection_ophta(idm); unite_donne_ophtaDto.setName("Un demi comprimé");
	    		//unite_donnee_ophtaService.updateUnite_donnee(idm, "uniteupdateInchallah", (long )3);
	    		//unite_donnee_ophtaService.DeleteupdateUniteDonneState((long )2);
	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
		        
	 //   } catch (Exception e) 
	        	 {
         System.out.println("Something went wrong.");
       }
	        	 
	        	 
	    	return "redirect:/maquette/configuration";
	    }
	 
	 @PostMapping("/addUniteDonnee")
	    public String addUniteDonnee( Model model ,@ModelAttribute("AdduniteDonneDto") Unite_donne_ophtaDto unite_donne_ophtaDto,
             BindingResult result )
	    {
	    	
	    	//try {
	    
		   System.out.println("okey//****.");
	    	
	    	
	    	//	 System.out.println("size//****."+unite_donne_ophtaDto.getUnite_donnee_ophta().length);
	    		for(int i = 0 ; i < unite_donne_ophtaDto.getUnite_donnee_ophta().length ;i++)
	    		{
	    			

	    			 System.out.println("okey//****.dd"+unite_donne_ophtaDto.getSection_ophtaname());
	    			 Unite_donne_ophtaDto  tmp = new Unite_donne_ophtaDto();
	    			 tmp.setName(unite_donne_ophtaDto.getUnite_donnee_ophta()[i]);
	    			 tmp.setSection_ophtaname(unite_donne_ophtaDto.getSection_ophtaname());
	    			 unite_donnee_ophtaService.Unite_donnee_ophtaAddsave(tmp , unite_donne_ophtaDto.getSection_ophtaname());
	    		}
	    		
	    		
	    		//unite_donne_ophtaDto.setIdsection_ophta(idm); unite_donne_ophtaDto.setName("Un demi comprimé");
	    		//unite_donnee_ophtaService.updateUnite_donnee(idm, "uniteupdateInchallah", (long )3);
	    		//unite_donnee_ophtaService.DeleteupdateUniteDonneState((long )2);
	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
	        	 
	        	 
	        	 
	        	 
	        	 
	        	 
	        	 User user = new User() ;
	        	 Date date = new Date();
	            	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	        	 String msg = " a fait un ajout  de "+unite_donne_ophtaDto.getUnite_donnee_ophta().length +"élément "
	    	       		 +"de section "
	    	        		+" "+section_ophtaService.FindSectionByIDSection( unite_donne_ophtaDto.getSection_ophtaname()).getName()+" : à l'heure :"+formatter.format(date); 
	        	 
	        	 
	        	 
	        	 journaleActionUser.journaleActionUserMethod(msg , "ajout" , formatter.format(date));
		        
	 //   } catch (Exception e) 
	        	 {
      System.out.println("Something went wrong.");
    }
	        	 	return "redirect:/maquette/configuration";
	    }
	 @PostMapping("{tenantId}/getSelectionByIdMaquette/{p}")
	    public ResponseEntity<?>  getSectionByIdMaquette(Model model  ,@PathVariable Long p) {
	    
		
		 List<Section_ophtaDto>	   resultJson =  new ArrayList<Section_ophtaDto>();;
		
		  System.out.println("Something went wrong.AA");
	    	
	     //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    
	     
	         for(int i =0 ; i< section_ophtaService.findSection_ophtaByIdMaquette(p).size() ; i++)
	            {
	        	  System.out.println("Something went wrong.BBB");
	        	 Section_ophta  section_ophta = section_ophtaService.findSection_ophtaByIdMaquette(p).get(i);
	        	 Section_ophtaDto  tmp  = new Section_ophtaDto();
	        	 tmp.setName(section_ophta.getName());
	        	 tmp.setIdsection_ophta(section_ophta.getIdsection_ophta());
	        	  System.out.println("Something went wrong.");
	        	 resultJson.add(tmp);
	            }
	     
	         List<Section_ophta> listsectionofMaquette =  section_ophtaService.findSection_ophtaByIdMaquette(p);
	         model.addAttribute("listsectionMaquette", listsectionofMaquette);
	        // System.out.println("Something went wrong.CC"+listsectionofMaquette.get(1).getName());
	         
	
             return  ResponseEntity.ok(resultJson); 
  
	    }
	 
	 
	 
	 
	 @PostMapping("/getSectionInfo/{maquette}")
	    public  ResponseEntity<?> getDossierByPatient( Model model, @PathVariable String tenantId, @PathVariable long maquette) {
	    	
		 Maquette_ophta_ALLinfo resultJson = new Maquette_ophta_ALLinfo();
	    	try
	    	{
	    		
	    		resultJson.setIdmaquette(maquette);
	    		//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	System.out.print("getDossierXXX");
	        	
	        	long e = 1;
	        	// dossier_medical gg =  patientService.findDossierByID();
	        	//System.out.print("uyeah inchllah workd"+patientService.findDossierByID().getAntecendents_descri());
	        	
	        	
	        	
	        	List<Section_ophta> f = section_ophtaService.findSection_ophtaByIdMaquette(maquette);
	        	

	
	   		  
	        	for(int j = 0 ; j< f.size() ;j++) {
	        		List<Unite_donnee_ophta> tmpUnit = new  ArrayList<Unite_donnee_ophta>();
	        
	        			  tmpUnit = unite_donnee_ophtaService.findUniteByIdSection(f.get(j).getIdsection_ophta());
	        			  f.get(j).setUnite_donne_ophta(tmpUnit);
	        			
	        	}
	        	System.out.print("unitedoonéé-----"+f.get(0).getUnite_donne_ophta().size());
	        	resultJson.setSection_ophtaByMaq(f);
	        
	        	
	        	
	        	
	    	} catch (Exception IOE) {
		           System.out.print(IOE);
			}
	    	
	   	
	        return  ResponseEntity.ok(resultJson); 
	    }
	 
	 
	 
	 
	 @PostMapping("/updateMaquette/{nameMaquette}/{maquetteId}")
	    public String updateMaquette( Model model ,@PathVariable String nameMaquette, @PathVariable Long maquetteId 
           )
	    {
	    	
	    	try {
	    
		   System.out.println("okey//update.");
	    	
	    	
		        maquette_ophtaService.updateMaquette(maquetteId, nameMaquette);
	    		
	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
	        	 
	        	 
	        	 
	        	 User user = new User() ;
	        	 Date date = new Date();
	            	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	        	 String msg = " a fait une modification   de nom de  maquette : "+maquette_ophtaService.FindMaquetteById(maquetteId).getMaquettename()+" "
	    	       		 +"de section "
	    	        		+"  : à l'heure :"+formatter.format(date); 
	        	 
	        	 
	        	 
	        	 journaleActionUser.journaleActionUserMethod(msg , "modofication" , formatter.format(date));
		        
	   } catch (Exception e) 
	        	 {
      System.out.println("Something went wrong.");
    }
	        	 	return "redirect:/maquette/configuration";
	    }
	 
	 @PostMapping("/updateSection/{nameSection}/{sectionId}/{pmaquette_ophta_idmaquette}")
	    public String  updateSection( Model model ,@PathVariable String nameSection, @PathVariable Long sectionId ,@PathVariable Long pmaquette_ophta_idmaquette
           )
	    {
	    	
	    	try {
	    
		   System.out.println("okey//update.");
	    	
	    	
		   section_ophtaService.updateSection_ophta(sectionId, nameSection, pmaquette_ophta_idmaquette);
	    		
	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
	        	 
	        	 
	        	 
	        	 
	        	 
	        	 User user = new User() ;
	        	 Date date = new Date();
	            	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	        	 String msg = " a fait une modification   de nom de  section : "+section_ophtaService.FindSectionByIDSection(sectionId).getName()+" "
	    	       		
	    	        		+"  : à l'heure :"+formatter.format(date); 
	        	 
	        	 
	        	 
	        	 journaleActionUser.journaleActionUserMethod(msg , "modofication" , formatter.format(date));
		        
	   } catch (Exception e) 
	        	 {
      System.out.println("Something went wrong.");
    }
	        	 	return "redirect:/maquette/configuration";
	    }
	
	 @PostMapping("/updateUnite/{idunite}/{unitename}/{sectionid}")
	    public String  updateUnite( Model model ,@PathVariable Long idunite, @PathVariable String unitename ,@PathVariable Long sectionid
        )
	    {
	    	
	    	try {
	    
		   System.out.println("okey//update.");
	    	
	    	
		 
		       unite_donnee_ophtaService.updateUnite_donnee(idunite, unitename, sectionid);
	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
	        	 
	        	 
	        	 
	        	 
	        	 User user = new User() ;
	        	 Date date = new Date();
	            	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	        	 String msg = " a fait une modification   de nom de  élement de sction : "+unite_donnee_ophtaService.findUniteByIdunite(idunite).getName()+" "
	    	       		
	    	        		+"  : à l'heure :"+formatter.format(date); 
	        	 
	        	 
	        	 
	        	 journaleActionUser.journaleActionUserMethod(msg , "modofication" , formatter.format(date));
		        
	   } catch (Exception e) 
	        	 {
   System.out.println("Something went wrong.");
 }
	        	 	return "redirect:/maquette/configuration";
	    }
	 
	 
	 @PostMapping("/deleteSection/{sectionId}")
	    public String deleteSection( Model model ,@PathVariable Long sectionId 
        )
	    {
	    	
	    	try {
	    
		   System.out.println("okey//delete.");
	    	
	    	
		        section_ophtaService.DeleteupdateSectionState(sectionId);
	    		
	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
	        	 
	        	 

	        	 User user = new User() ;
	        	 Date date = new Date();
	            	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	        	 String msg = " a fait une suppression    de  sction : "+section_ophtaService.FindSectionByIDSection(sectionId).getName()+" "
	    	       		
	    	        		+"  : à l'heure :"+formatter.format(date); 
	        	 
	        	 
	        	 
	        	 journaleActionUser.journaleActionUserMethod(msg , "suppression" , formatter.format(date));
		        
	   } catch (Exception e) 
	        	 {
   System.out.println("Something went wrong.");
 }
	        	 	return "redirect:/maquette/configuration";
	    }
	 
	 @PostMapping("/deleteUniteDonnee/{uniteIid}")
	    public String deleteUniteDonnee( Model model ,@PathVariable Long uniteIid 
     )
	    {
	    	
	    	try {
	    
		   System.out.println("okey//delete.");
	    	
	    	
		        unite_donnee_ophtaService.DeleteupdateUniteDonneState(uniteIid);	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
	        	 
	        	 
	        	 
	        	 User user = new User() ;
	        	 Date date = new Date();
	            	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	        	 String msg = " a fait une suppression d'élément "
	    	       		 +""+unite_donnee_ophtaService.findUniteByIdunite(uniteIid).getName()+"de section "
	    	        		+" "+unite_donnee_ophtaService.findUniteByIdunite(uniteIid).getSection_ophta().getName()+" : à l'heure :"+formatter.format(date); 
	        	 
	        	 
	        	 
	        	 journaleActionUser.journaleActionUserMethod(msg , "suppression" , formatter.format(date));
	        	 ////journalisation
	        	
	        	 
	        	 ////fin journalisation
		        
	   } catch (Exception e) 
	        	 {
System.out.println("Something went wrong."+e);
}
	        	 	return "redirect:/maquette/configuration";
	    }
	 @PostMapping("/deleteMaquette/{maquetteId}")
	    public String deleteMaquette( Model model ,@PathVariable Long maquetteId 
     )
	    {
	    	
	    	try {
	    
		   System.out.println("okey//delete.");
	    	
	    	
		        maquette_ophtaService.DeleteupdateMaquetteState(maquetteId);
	    		
	    		
	    		
	    		 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	        	 model.addAttribute("listpatient", patientService.findAllPatient());
	        	
	        	 model.addAttribute("AddmaquetteDto", new Maquette_ophtaDto()); 
	        	 
	        	 model.addAttribute("patientsendform", new PatientEmailSendDto()); 
	        	 
	        	 model.addAttribute("consultsyntheseform", new ConsultationSyntheseDto()); 
	        	 
	        	 model.addAttribute("listdossier",dossierMedicalService.DossierMedicalfindALL());
	        	
	        	 model.addAttribute("dossierform", new DossierMedicalDto());
	        	 
	        	 
	        	 
	        	 

	        	 User user = new User() ;
	        	 Date date = new Date();
	            	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	        	 String msg = " a fait une suppression    de  maquette : "+maquette_ophtaService.FindMaquetteById(maquetteId).getMaquettename()+" "
	    	       		
	    	        		+"  : à l'heure :"+formatter.format(date); 
	        	 
	        	 
	        	 
	        	 journaleActionUser.journaleActionUserMethod(msg , "suppression" , formatter.format(date));
		        
	   } catch (Exception e) 
	        	 {
System.out.println("Something went wrong.");
}
	        	 	return "redirect:/maquette/configuration";
	    }
	
}
