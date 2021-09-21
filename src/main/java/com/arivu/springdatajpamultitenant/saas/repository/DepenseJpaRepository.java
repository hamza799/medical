package com.arivu.springdatajpamultitenant.saas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.arivu.springdatajpamultitenant.saas.model.Depense;


@Repository
public interface DepenseJpaRepository  extends  JpaRepository<Depense, Long> {

	
	@Transactional
    @Modifying
    @Query(value ="update depense m set m.state_of_delete = 1   "
    		+ "where m.id = :pid", nativeQuery=true)
    void DeleteupdateRecetteState(@Param(value = "pid") long pid
    		);
}
