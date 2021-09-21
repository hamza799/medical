package com.arivu.springdatajpamultitenant.saas.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.arivu.springdatajpamultitenant.saas.model.User;
import com.arivu.springdatajpamultitenant.saas.web.dto.UserRegistrationDto;



public interface UserService extends UserDetailsService {

    User findByEmail(String email);

    User save(UserRegistrationDto registration);
    
     
}
