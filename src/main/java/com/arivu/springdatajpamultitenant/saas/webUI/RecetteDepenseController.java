package com.arivu.springdatajpamultitenant.saas.webUI;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


import com.arivu.springdatajpamultitenant.saas.help.JournaleActionUser;
import com.arivu.springdatajpamultitenant.saas.model.User;
import com.arivu.springdatajpamultitenant.saas.service.PatientService;
import com.arivu.springdatajpamultitenant.saas.service.RecetteService;
import com.arivu.springdatajpamultitenant.saas.web.dto.AllDepenseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.AllPatientDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.AllRecetteDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DepenseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DossierMedicalDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.RecetteDto;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.mysql.cj.xdevapi.JsonArray;



@Controller
@RequestMapping("/recetteDepense")
public class RecetteDepenseController {

     @Autowired
     private RecetteService recetteService ;
	
     
 	
 	@Autowired
 	private JournaleActionUser journaleActionUser ;
 
	 @Autowired
	 private PatientService patientService;
	 
	 
	 @ModelAttribute("recette")
	    public RecetteDto Recette() {
		 
		 return new RecetteDto();
	    }
	 
	 @ModelAttribute("depense")
	    public DepenseDto Depense() {
		 
		 return new DepenseDto();
	    }
	
	 
	 
	 @PostMapping("/registerrecette")
	    public String registerRecette(@ModelAttribute("recette") RecetteDto RecetteDto,
	                                      BindingResult result , Model model ) throws IOException{

		 try{
	 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	 System.out.println("id : "+RecetteDto.getPatientrecette()+" other : "+RecetteDto.getModepaiement());
	 
	 System.out.println("id : "+RecetteDto.getPatientrecette()+" oth"+RecetteDto.getLocalDateTimerecette()+"er : "+RecetteDto.getModepaiement());
	recetteService.recetteaddBypatient(RecetteDto);
	
	
	User user = new User() ;
	 Date date = new Date();
	   	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	 String msg = " a fait un ajout de recette      du  patient  : "+patientService.findPatientById(RecetteDto.getPatientrecette()).getName()+" "
	   		
	    		+"  : à l'heure :"+formatter.format(date); 
	 
	 
	 
	journaleActionUser.journaleActionUserMethod(msg , "ajout" , formatter.format(date));
     
	 } catch (Exception e) {
         System.out.println("Something went wrong.");
         return "erreurPage";
       }
	        return "redirect:/";
	    }
	
	 
	 @PostMapping("/registerdepense")
	    public String registerDepense(@ModelAttribute("depense") DepenseDto DepenseDto,
	                                      BindingResult result , Model model ) throws IOException{
try {
		 
	 //model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	 
	recetteService.depenseaddBypatient(DepenseDto);
	
	
	User user = new User() ;
	 Date date = new Date();
	   	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	 String msg = " a fait un ajout de depense      du  motif de depense   : "+DepenseDto.getMotifdepense()+" de montant :  "+DepenseDto.getMontant()
	   		
	    		+"  : à l'heure :"+formatter.format(date); 
	 
	 
	 
	journaleActionUser.journaleActionUserMethod(msg , "ajout" , formatter.format(date));
	 } catch (Exception e) {
         System.out.println("Something went wrong.");
         return "erreurPage";
       }
	        return "redirect:/";
	    }
	 
	 
	 
	
	 
	 @PostMapping("/getAllRecette")
	    public @ResponseBody AllRecetteDto   getAllRecette( Model model) throws JSONException, JsonParseException, JsonMappingException, IOException, SQLException
	    {
	      	List<Object[]>	   resultJson = new ArrayList<Object[]>();
	      	JsonArray obj = null;
	      	JSONObject jsonObj = null ;
	      	JSONArray jsonArr = null ;
	      	AllRecetteDto result = new AllRecetteDto();
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	
	    	
	    	
	    	

	    			     
	    			     
	       System.out.println("inchllah X2:"+recetteService.getAllRecette().get(0));

	    	HashMap<String, Object> yourHashMap = new HashMap();
	   
	    	
	    	
	    	for(int h= 0 ; h< recetteService.getAllRecette().size() ; h++)
	    	{
	    		JSONArray array  = new JSONArray();
	    		if(recetteService.getAllRecette().get(h) != null )
	    		{
	    			 array = new JSONArray(recetteService.getAllRecette().get(h)); 
	    		}
	    		 
		    	for(int i=0; i < array.length(); i++)   
		    	{  
		    	 jsonObj = array.getJSONObject(i); 
		    	 Object[]  o = new   Object[8];
		    	 o[0]=jsonObj.getString("id");
		    	 o[1]=jsonObj.getString("modepaiement");
		    	 
		    	 o[2]=jsonObj.getString("tarif_consultation");
		    	 Long  ide =  Long.parseLong(jsonObj.getString("patient_idonglet"));
		    	 
		    	 o[6] = ide ; 
		    	 o[3]=patientService.findPatientById(ide).getName();
		    	 
		    	 o[4]=jsonObj.getString("local_date_time");
		       	 o[5]=jsonObj.getString("remarque");
		       	 o[7]=jsonObj.getString("state_of_delete");
		    
		    	
		       	if(Integer.parseInt(o[7].toString()) == 0 )
		    	{
		    		resultJson.add(o);
		    	}
		    	//yourHashMap.put(""+i, new Gson().fromJson(jsonObj.toString(), HashMap.class));
		    	}  
	    	}
	    	
	
	    	
	    
	            System.out.println(jsonObj);
   
	               
	            result.setResult(resultJson);
		    	return  result; 
	    	    	
	    }
	
	
	 

	 @PostMapping("/getAllDepense")
	    public @ResponseBody AllDepenseDto   getDepenseRecette( Model model) throws JSONException, JsonParseException, JsonMappingException, IOException, SQLException
	    {
	      	List<Object[]>	   resultJson = new ArrayList<Object[]>();
	      	JsonArray obj = null;
	      	JSONObject jsonObj = null ;
	      	JSONArray jsonArr = null ;
	      	AllDepenseDto result = new AllDepenseDto();
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	
	    	
	    	
	    	

	    			     
	    			     
	       System.out.println("inchllah X2:"+recetteService.getAllDepense().get(0));

	    	HashMap<String, Object> yourHashMap = new HashMap();
	   
	    	
	    	
	    	for(int h= 0 ; h< recetteService.getAllDepense().size() ; h++)
	    	{
	    		
	    		
	    		JSONArray array  = new JSONArray();
	    		if(recetteService.getAllDepense().get(h) != null )
	    		{
	    			 array = new JSONArray(recetteService.getAllDepense().get(h)); 
	    		}
	    		 
		    	for(int i=0; i < array.length(); i++)   
		    	{  
		    	 jsonObj = array.getJSONObject(i); 
		    	 Object[]  o = new   Object[7];
		    	 o[0]=jsonObj.getString("id");
		    	 o[1]=jsonObj.getString("depense_local_date_time");
		    	 
		    	 o[2]=jsonObj.getString("montant");
		    	 o[3]=jsonObj.getString("motifdepense");
		    	 
		    	 o[4]=jsonObj.getString("remarque_depense");
		       	 o[5]=jsonObj.getString("patient_idonglet");
		       	 o[6]=jsonObj.getString("state_of_delete");
		    	 System.out.print(" value of stateof "+ o[6]);
		     
		    	if(Integer.parseInt(o[6].toString()) == 0 )
		    	{
		    		resultJson.add(o);
		    	}
		    	
		    	//yourHashMap.put(""+i, new Gson().fromJson(jsonObj.toString(), HashMap.class));
		    	}  
	    	}
	    	
	
	    	
	    
	            System.out.println(jsonObj);
   
	               
	            result.setResult(resultJson);
		    	return  result; 
	    	    	
	    }
	 
	 
	    @PostMapping("/deleterecettePost/{idrecette}/{idpatient}")
	    public String deleterecettePost( Model model , @PathVariable long idrecette , @PathVariable long idpatient)
	    {
	    	
	    	try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	recetteService.DeleteupdateRecetteState(idrecette);
	    	String name= patientService.findPatientById(idpatient).getName();
	    	
	    	//model.addAttribute("listpatient", patientService.findAllPatient());
	    	
	    	
	    	
	    	User user = new User() ;
	      	 Date date = new Date();
	          	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	      	 String msg = " a fait une suppression   du recette   du patient: "+name+" "
	  	       		
	  	        		+"  : à l'heure :"+formatter.format(date); 
	      	 
	      	 
	      	 
	      	journaleActionUser.journaleActionUserMethod(msg , "suppression" , formatter.format(date));
	    	
	    	
	    	
	    	 } catch (Exception e) {
	             System.out.println("Something went wrong.");
	             return "erreurPage";
	           }
	    	return "redirect:/";
	    }
	    
	    @PostMapping("/deletedepensePost/{iddepense}")
	    public String deletedepensePost( Model model , @PathVariable long iddepense )
	    {
	    	
	    	try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	recetteService.DeleteupdateDepenseState(iddepense);
	    
	    	
	    	//model.addAttribute("listpatient", patientService.findAllPatient());
	    	
	    	
	    	
	    	User user = new User() ;
	      	 Date date = new Date();
	          	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	      	 String msg = " a fait une suppression   du depense   :  "
	  	       		
	  	        		+"  : à l'heure :"+formatter.format(date); 
	      	 
	      	 
	      	 
	      	journaleActionUser.journaleActionUserMethod(msg , "suppression" , formatter.format(date));
	    	
	    	
	    	
	    	 } catch (Exception e) {
	             System.out.println("Something went wrong.");
	             return "erreurPage";
	           }
	    	return "redirect:/";
	    }
	
}
