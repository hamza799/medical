/*
 * package com.arivu.springdatajpamultitenant.repository.master;
 * 
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param;
 * 
 * import com.arivu.springdatajpamultitenant.entity.master.
 * MultitenantcyMasterDatasourceEntity;
 * 
 * 
 * public interface IMultitenancyMasterDatasourceRepository extends
 * JpaRepository<MultitenantcyMasterDatasourceEntity, Long>{
 * 
 * MultitenantcyMasterDatasourceEntity findByDataSourceKey(String
 * dataSourceKey);
 * 
 * @Query(value =
 * "select * from multitenancy_master_datasourc b where b.DATASOURCE_SCHEMA_NAME :datasourcename "
 * , nativeQuery=true) MultitenantcyMasterDatasourceEntity
 * findDatabaseByName(@Param("datasourcename") String sourceName); }
 * 
 * 
 */