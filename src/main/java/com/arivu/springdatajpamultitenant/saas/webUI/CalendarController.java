package com.arivu.springdatajpamultitenant.saas.webUI;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;


import com.arivu.springdatajpamultitenant.saas.repository.EventJpaRepository;



@Controller
public class CalendarController {
	
	@Autowired
	private EventJpaRepository eventRepository; 
	
	@RequestMapping(value="/home", method=RequestMethod.GET) 
	public ModelAndView index(@PathVariable String tenantId, Model model) {
		return new ModelAndView("indexApp");
	}
	
	@RequestMapping(value="/staticcalendar", method=RequestMethod.GET) 
	public ModelAndView staticcalendar() {
		return new ModelAndView("staticcalendar");
	}
	
	@RequestMapping(value="/calendar", method=RequestMethod.GET) 
	public ModelAndView calendar() {
		return new ModelAndView("calendar");
	}
	
	@RequestMapping(value="/jsoncalendar", method=RequestMethod.GET) 
	public ModelAndView jsoncalendar() {
		return new ModelAndView("jsoncalendar");
	}
	
	@RequestMapping(value="{tenantId}/eventlist", method=RequestMethod.GET) 
	public String events(HttpServletRequest request,@PathVariable String tenantId, Model model) {
		//model.addAttribute(SpringDataJPAMultitenantConstants.TENANT_ID, tenantId);
		model.addAttribute("events", eventRepository.findAll());
		return "events";
	}
}


