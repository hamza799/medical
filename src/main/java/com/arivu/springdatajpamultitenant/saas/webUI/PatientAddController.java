package com.arivu.springdatajpamultitenant.saas.webUI;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonSimpleJsonParser;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


import com.arivu.springdatajpamultitenant.saas.help.JournaleActionUser;
import com.arivu.springdatajpamultitenant.saas.model.Patient2;
import com.arivu.springdatajpamultitenant.saas.model.User;
import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese;
import com.arivu.springdatajpamultitenant.saas.service.PatientService;
import com.arivu.springdatajpamultitenant.saas.web.dto.AllPatientDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.ConsultationSyntheseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DossierMedicalDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.PatientAddDto;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.mysql.cj.xdevapi.JsonArray;


@Controller
@RequestMapping("/patientadd")
public class PatientAddController {
	
	@Autowired
	private JournaleActionUser journaleActionUser;
	
	 @Autowired
	    private PatientService patientService;
	 
	 

 //Setting Tab
	 
	 
	 @ModelAttribute("patientform")
	    public PatientAddDto patientAddDtok() {
	        return new PatientAddDto();
	    }

	 @GetMapping
	    public String ShowPatientAdd(Model model) {
		 model.addAttribute("listpatient", patientService.findAllPatient());
	    	
	        return "redirect:/";
	    }
	    
	    @PostMapping("/addpatientPost")
	    public String registerpatient(@ModelAttribute("patientform") PatientAddDto patientDto,
	                                      BindingResult result , Model model ){

	    	try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
//	        System.out.print(ongletDto.getValuesousOnglet()[2]+"aqs"+ongletDto.getValuesousOnglet()[0]+"la "+ongletDto.getValuesousOnglet()[1]+"sd+valeur :"+ongletDto.getName()+"radio"+ongletDto.getRadioSousOnglet());
	        
	   	patientService.PatientAddsave(patientDto);;
	        		 
	        ///ongletService.save(ongletDto);
	   // System.out.print("dd"+ongletService.findAllOnglet().get(3).getSousOnglet().toString());
	       //model.addAttribute("listong", ongletService.findAllOnglet());
		//model.addAttribute("listpatient", patientService.findAllPatient());
		
		
		User user = new User() ;
      	 Date date = new Date();
          	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
      	 String msg = " a fait un ajout      du patient  : "+patientDto.getName()+" "
  	       		
  	        		+"  : à l'heure :"+formatter.format(date); 
      	 
      	 
      	 
      	journaleActionUser.journaleActionUserMethod(msg , "ajout" , formatter.format(date));
		
	    	} catch (Exception e) {
		         System.out.println("Something went wrong.");
		         return "erreurPage";
		       }
	        return "redirect:/";
	    }
	    
	    
	    @PostMapping("/deletepatientPost/{patient}")
	    public String deletePatient( Model model  , @PathVariable long patient)
	    {
	    	
	    	try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	String name= patientService.findPatientById(patient).getName();
	    	patientService.deletePatient(patient);
	    	
	    	
	    	//model.addAttribute("listpatient", patientService.findAllPatient());
	    	
	    	
	    	
	    	User user = new User() ;
	      	 Date date = new Date();
	          	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	      	 String msg = " a fait une suppression   du patient  : "+name+" "
	  	       		
	  	        		+"  : à l'heure :"+formatter.format(date); 
	      	 
	      	 
	      	 
	      	journaleActionUser.journaleActionUserMethod(msg , "suppression" , formatter.format(date));
	    	
	    	
	    	
	    	} catch (Exception e) {
		         System.out.println("Something went wrong.");
		         return "erreurPage";
		       }
	    	return "redirect:/";
	    }
	    
	    
	    @PostMapping("/updatepatientPost")
	    public String updatePatient( @ModelAttribute("patientform") PatientAddDto patientDto,
                BindingResult result , Model model )
	    {
	    	
	    	try {
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	
	    	 
	    	patientService.updatePatient(patientDto.getPatientd()
	    			, patientDto.getAdresse()
	    			, patientDto.getCin()
	    			, patientDto.getVille()
	    			, patientDto.getEmail()
	    			, patientDto.getName()
	    			, patientDto.getNumtelephone());
	    	
	    	//model.addAttribute("listpatient", patientService.findAllPatient());
	    	
	    	
	    	
	    	User user = new User() ;
	      	 Date date = new Date();
	          	SimpleDateFormat formatter =  new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); ;
	      	 String msg = " a fait une modification   du patient  : "+patientDto.getName()+" "
	  	       		
	  	        		+"  : à l'heure :"+formatter.format(date); 
	      	 
	      	 
	      	 
	      	journaleActionUser.journaleActionUserMethod(msg , "modification" , formatter.format(date));
	    	
	    	
		 } catch (Exception e) {
	         System.out.println("Something went wrong.");
	         return "erreurPage";
	       }
	    	return "redirect:/";
	    	 //return "erreurPage";
	    }
 
 
	    
	    @PostMapping("/getAllPatient")
	    public @ResponseBody AllPatientDto   getAllPatient( Model model ) throws JSONException, JsonParseException, JsonMappingException, IOException, SQLException
	    {
	      	List<Object[]>	   resultJson = new ArrayList<Object[]>();
	      	List<Object[]>	   resultJsonSorted = new ArrayList<Object[]>();
	      	JsonArray obj = null;
	      	JSONObject jsonObj = null ;
	      	JSONArray jsonArr = null ;
	      	AllPatientDto result = new AllPatientDto();
	    	//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
	    	
	    	
	       System.out.println("inchllah X2:"+patientService.PatientFindAll());

	    	HashMap<String, Object> yourHashMap = new HashMap();
	   
	    	
	    	
	    	for(int g = 0 ; g < patientService.PatientFindAll().size() ; g++)
	    	{
	    		
	    		JSONArray array = new JSONArray() ; 
	    		if(patientService.PatientFindAll().get(g) != null)
	    		{
	    			 array = new JSONArray(patientService.PatientFindAll().get(g));  
	    		}
	    	
		    	
	    		
	    		for(int i=0; i < array.length(); i++)   
		    	{  
		    	 jsonObj = array.getJSONObject(i); 
		    	 Object[]  o = new   Object[8];
		    	 o[0]=jsonObj.getString("name");
		    	 o[1]=jsonObj.getString("email");
		    	 
		    	 o[2]=jsonObj.getString("numtelephone");
		    	 o[3]=jsonObj.getString("cin");
		    	 
		    	 o[4]=jsonObj.getString("adresse");
		    	 o[5]=jsonObj.getString("ville");
		    	 o[6]=jsonObj.getString("id");
		    	 o[7]=jsonObj.getString("state_of_delete");
		    	
		    		if(Integer.parseInt(o[7].toString()) == 0 )
			    	{
			    		resultJson.add(o);
			    	}
		    	//yourHashMap.put(""+i, new Gson().fromJson(jsonObj.toString(), HashMap.class));
		    	}  
	    	}
	    	
	 
	    	
	    	
	    
	            System.out.println(jsonObj);
      
	               
	    
	            
	            
	            String[] namePatient  = new String[resultJson.size()]  ;
	            for(int  a = 0 ; a < resultJson.size() ; a ++ )
	            {
	            	namePatient[a] = resultJson.get(a)[0].toString();
	            }
	            
	            Arrays.sort(namePatient);  
	            
	            for(int  a = 0 ; a < namePatient.length ; a ++ )
	            {
	            	
	            	for(int  h = 0  ; h <  resultJson.size() ; h++)
	            	{
	            	      
	            		//System.out.print(namePatient[h]+" try to hamza sorte"+ resultJson.get(a)[0].toString());
	            		if(resultJson.get(h)[0].toString() == namePatient[a])
            			{
	            			//System.out.print(namePatient[h]+" try to a=> "+a+" okey h  "+h+"  set "+h+" hamza sorte"+ resultJson.get(a)[0].toString());
	            			
	            			Object[] help = resultJson.get(h) ; 
	            			Object[]  halp2 = resultJson.get(h);
	            			//Object[] help3 = resultJson.set(h, help);
	            		
	            			
	            			
	            		//	resultJsonSorted.add( help);
	            	///	System.out.print(namePatient[h]+" try to sorte"+ resultJson.get(a)[0].toString());
	            			resultJsonSorted.add(help);          
            			}
	            	}
	            	
	            }
	            
	            result.setResult(resultJsonSorted);
	          //prints the sorted string array in ascending order  
	          System.out.println(resultJsonSorted.get(0)[0]+"this array sorted"+Arrays.toString(namePatient)); 
		    	return  result; 
	    	    	
	    }
	    
	    
}
