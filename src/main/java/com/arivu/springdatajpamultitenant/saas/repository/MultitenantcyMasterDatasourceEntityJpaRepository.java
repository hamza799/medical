/*
 * package com.arivu.springdatajpamultitenant.saas.repository;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param; import
 * org.springframework.stereotype.Repository;
 * 
 * import com.arivu.springdatajpamultitenant.entity.master.
 * MultitenantcyMasterDatasourceEntity;
 * 
 * 
 * 
 * @Repository public interface MultitenantcyMasterDatasourceEntityJpaRepository
 * extends JpaRepository<MultitenantcyMasterDatasourceEntity, Long> {
 * 
 * 
 * 
 * 
 * @Query(nativeQuery = true,value = "call getDataBaseInfo(:databaseName)")
 * MultitenantcyMasterDatasourceEntity findIdDataBaseStored(@Param(value =
 * "databaseName") String surname); }
 */