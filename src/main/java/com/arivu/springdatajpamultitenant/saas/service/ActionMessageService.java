package com.arivu.springdatajpamultitenant.saas.service;

import java.util.List;

import com.arivu.springdatajpamultitenant.saas.model.actionmessage;

public interface ActionMessageService {

	
	public void saveActionmsg(ActionMsgModel actionmsg);
	
	public List<actionmessage> findallActionMessage();
}
