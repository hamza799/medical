package com.arivu.springdatajpamultitenant.saas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.arivu.springdatajpamultitenant.saas.model.actionmessage;


@Repository
public interface ActionMessageJpaRepository  extends  JpaRepository<actionmessage, Long>{

}
