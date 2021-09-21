package com.arivu.springdatajpamultitenant.saas.webUI;


import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


import com.arivu.springdatajpamultitenant.saas.config.BadDateFormatException;
import com.arivu.springdatajpamultitenant.saas.model.Event;
import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;
import com.arivu.springdatajpamultitenant.saas.repository.EventJpaRepository;
import com.arivu.springdatajpamultitenant.saas.service.DossierMedicalService;
import com.arivu.springdatajpamultitenant.saas.service.PatientService;



@RestController 
public class EventController {
	
	@Autowired
	private EventJpaRepository eventRepository;


	
	@Autowired
	private PatientService patientService;
	
	@RequestMapping(value="/savinglife/allevents", method=RequestMethod.GET)
	public List<Event> allEvents(Model model ) {
		//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);

		List<Event> namesList = eventRepository.findAll();
		try {
		
		List<Event> resultevents = new ArrayList<Event>();
		/*
		 * for (int i = 0; i < namesList.size(); i++) { Event event = namesList.get(i);
		 * event.setStart(event.getStart().minusMonths(1));
		 * event.setFinish(event.getFinish().minusMonths(1)); resultevents.add(event);
		 * 
		 * }
		 */
	 } catch (Exception e) {
         System.out.println("Something went wrong.");
       }
     
		return namesList;
	}
	public Date convertToDateViaSqlTimestamp(LocalDateTime dateToConvert) {
	    return java.sql.Timestamp.valueOf(dateToConvert);
	}
	@RequestMapping(value="/savinglife/event", method=RequestMethod.POST)
	public Event addEvent(Model model ,@RequestBody Event event) {
		
		Event created  = null ;
		try {
		//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		/*
		 * event.setStart(event.getStart()); event.setFinish(null);
		 */
		 created = eventRepository.save(event);
		
		} catch (Exception e) {
	        System.out.println("Something went wrong.");
	      }
		
		return created; 
	}

	@RequestMapping(value="/savinglife/event", method=RequestMethod.PATCH)
	public Event updateEvent(@RequestBody Event event,Model model ) {
		try{
		//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		
	} catch (Exception e) {
        System.out.println("Something went wrong.");
      }
    
		return eventRepository.save(event);
	}

	@RequestMapping(value="/savinglife/event", method=RequestMethod.DELETE)
	public void removeEvent(@RequestBody Event event ,Model model) {
		
   try{
		//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		eventRepository.delete(event);
	} catch (Exception e) {
        System.out.println("Something went wrong.");
      }
    
	}
	
	@RequestMapping(value="/savinglife/events", method=RequestMethod.GET)
	public List<Event> getEventsInRange(@RequestParam(value = "start", required = true) String start, 
										@RequestParam(value = "end", required = true) String end,
										@PathVariable String tenantId,Model model) {
		
		//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		Date startDate = null;
		Date endDate = null;
		SimpleDateFormat inputDateFormat=new SimpleDateFormat("yyyy-MM-dd");
		
		try {
			startDate = inputDateFormat.parse(start);
		} catch (Exception e) {
			throw new BadDateFormatException("bad start date: " + start);
		}
		
		try {
			endDate = inputDateFormat.parse(end);
		} catch (Exception e) {
			throw new BadDateFormatException("bad end date: " + end);
		}
		
		LocalDateTime startDateTime = LocalDateTime.ofInstant(startDate.toInstant(),
                ZoneId.systemDefault());
	
		
		LocalDateTime endDateTime = LocalDateTime.ofInstant(endDate.toInstant(),
                ZoneId.systemDefault());
		
		return eventRepository.findByDateBetween(startDateTime, endDateTime); 
	}
	
	

    
   
}