package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arivu.springdatajpamultitenant.saas.model.actionmessage;
import com.arivu.springdatajpamultitenant.saas.repository.ActionMessageJpaRepository;

@Service
public class ActionMessageServiceImp implements ActionMessageService {

	
	@Autowired
	private ActionMessageJpaRepository actionMessageJpaRepository;
	
	
	public void saveActionmsg(ActionMsgModel actionmsg)
	{
		
		 actionmessage actionmsge = new actionmessage() ; 
		
	     actionmsge.setNom(actionmsg.getNom());
		actionmsge.setAction(actionmsg.getAction());
		actionmsge.setMessage(actionmsg.getMessage());
		actionmsge.setDate(actionmsg.getDate());
		actionmessage saves = actionMessageJpaRepository.save(actionmsge);
	}
	
	public List<actionmessage> findallActionMessage()
	{
		return actionMessageJpaRepository.findAll();
	}
	
	
}
