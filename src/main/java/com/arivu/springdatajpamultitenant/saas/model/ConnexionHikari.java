package com.arivu.springdatajpamultitenant.saas.model;



import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.zaxxer.hikari.HikariDataSource;

public class ConnexionHikari {

	private String url;
	private HikariDataSource dataSource;
	private String port;
	private String tenant;
	private String username;
	private String passeword;
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public HikariDataSource getDataSource() {
		return dataSource;
	}
	public void setDataSource(HikariDataSource dataSource) {
		this.dataSource = dataSource;
	}
	
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	
	public String getTenant() {
		return tenant;
	}
	public void setTenant(String tenant) {
		this.tenant = tenant;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPasseword() {
		return passeword;
	}
	public void setPasseword(String passeword) {
		this.passeword = passeword;
	}
	public ConnexionHikari(String url, HikariDataSource dataSource) {
		super();
		this.url = url;
		this.dataSource = dataSource;
	}
	public ConnexionHikari() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Connexion [url=" + url + ", dataSource=" + dataSource + "]";
	}
	
	
	
	
}
