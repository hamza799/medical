package com.arivu.springdatajpamultitenant.saas.repository;

import java.io.IOException;
import java.nio.charset.Charset;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.transaction.Transactional;

import org.apache.commons.beanutils.DynaBean;
import org.apache.commons.beanutils.DynaProperty;
import org.apache.commons.beanutils.ResultSetDynaClass;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.codec.Utf8;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;


import com.arivu.springdatajpamultitenant.saas.model.ConnexionHikari;
import com.arivu.springdatajpamultitenant.saas.model.Patient2;
import com.mysql.cj.jdbc.CallableStatement;
import com.mysql.cj.jdbc.result.ResultSetMetaData;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariConfig;


@Component 
@Transactional
public class PatientRepositoryImp {

	private static final Charset UTF_8 = Charset.forName("UTF-8");
	private static final Charset ISO = Charset.forName("ISO-8859-1");
	private static List<ConnexionHikari> list = new ArrayList<>();

	

	
	
	


	

	public PatientRepositoryImp() {
		super();
		// TODO Auto-generated constructor stub
	}

	public java.sql.Statement getStatement(String databaseUser , String databasePassword , String databseServer) throws SQLException {
		java.sql.Connection con = null;
		java.sql.Statement stmt = null;

		HikariDataSource dataSource = null;

		

		String tenantId = "e9990765808059eb2ab8319a7d9b27f74dfad35e878c7678b2b84acf480814cc";
		String tenantUrl = databseServer;
		String tenantPort = "3306";
		String tenantUser = databaseUser;
		String tenantPass = databasePassword;

		if (isExiste(tenantId, tenantUrl, tenantPort) != 0) {
			dataSource = list.get(isExiste(tenantId, tenantUrl, tenantPort) - 1).getDataSource();

			dataSource.setUsername(tenantUser);
			dataSource.setPassword(tenantPass);
			con = dataSource.getConnection();
			stmt = con.createStatement();
			System.out.println("---- connection existe : " + tenantId);
            
			return stmt;
		} else {
			System.out.println("---- connection A : ");
			HikariConfig config = new HikariConfig();
			config.setJdbcUrl("jdbc:mysql://" + tenantUrl + ":" + tenantPort + "/" + tenantId
					+ "?verifyServerCertificate=false&useSSL=false");
			config.setUsername(tenantUser);
			config.setPassword(tenantPass);
			config.addDataSourceProperty("minimumIdle", "2");
			config.addDataSourceProperty("maximumPoolSize", "10");

			dataSource = new HikariDataSource(config);
			System.out.println("---- connection b : " + dataSource.getConnection());
			con = null;
			stmt = null;

			con = dataSource.getConnection();
			System.out.println("---- connection D : " + con);
			stmt = con.createStatement();
			
			System.out.println("---- connection E : " + stmt);
			System.out.println("---- create new connection : " + tenantId);
			ConnexionHikari connexion = new ConnexionHikari();
			connexion.setUrl(tenantUrl);
			connexion.setTenant(tenantId);
			connexion.setPort(tenantPort);
			connexion.setDataSource(dataSource);
			list.add(connexion);
			return stmt;
		}
	}

	public static int isExiste(String tenantId, String tenantUrl, String tenantPort) {
		int i = 0;
		try {
			while (list.size() > 0) {
				if (list.get(i).getUrl().equals(tenantUrl)) {
					if (list.get(i).getPort().equals(tenantPort)) {
						if (list.get(i).getTenant().equals(tenantId))
							return (i + 1);
						else
							i++;
					} else
						i++;
				} else
					i++;
			}
		} catch (Exception e) {
		}

		return 0;
	}

	@ResponseBody
	public String  GetQueryValueDao(String xnameProcedure, List<Object> ParametresProcedure , String databaseUser , String databasePassword , String databseServer)
			throws SQLException, IOException {

		String resultQueryValue = "";
		 String value = "" ;

	ArrayList<Object> result = new ArrayList<Object>();

	ResultSet rs = null;
	java.sql.CallableStatement cs = null ; 
	java.sql.Connection con = null ; 
	try {
		String parametreFactory = "?";
		

		for (int i = 0; i < ParametresProcedure.size(); i++) {
			if (i >= 1) {
				parametreFactory = parametreFactory.concat(",?");

			}
			
		}
		if (ParametresProcedure.size() != 0) {
			
			 con =  getStatement(databaseUser,databasePassword ,databseServer).getConnection();
			 cs = con.prepareCall("{CALL " + xnameProcedure + "(" + parametreFactory + ")}");
				

			 
			for (int i = 0; i < ParametresProcedure.size(); i++) {
				cs.setObject(i + 1, ParametresProcedure.get(i));

			}

			List<Object> liste = new ArrayList<>();
			//cs.executeQuery();
			rs = cs.executeQuery();
	
			
			ResultSetMetaData rsmd = (ResultSetMetaData) rs.getMetaData();
		} else {
			
			 con =  getStatement(databaseUser,databasePassword ,databseServer).getConnection();
			 cs = con.prepareCall("{CALL " + xnameProcedure + "()}");

			 
			
			List<Object> liste = new ArrayList<>();

			rs = cs.executeQuery();


			ResultSetMetaData rsmd = (ResultSetMetaData) rs.getMetaData();
			
		}


		
		


		
		
		
	
		Iterator rows = (new ResultSetDynaClass(rs)).iterator();
		String json2 = null ; 
		DynaBean row = (DynaBean) rows.next();
		DynaProperty[] dynaProperties = row.getDynaClass().getDynaProperties();
		
		
		 resultQueryValue = rs.getString(1);
         
		 byte[] ptext = resultQueryValue.getBytes(ISO); 
		 resultQueryValue = new String(ptext, UTF_8); 
		

		 

		 rs.close(); 
		    cs.close();
		con.close();
		   

		System.out.println(con.isClosed()+""+cs.isClosed()+""+rs.isClosed()+"Sucessss "+value);

	}catch(

	SQLException e)
	{
		
		e.printStackTrace();
		
		
	}finally
	{
		if(rs!=null)
		{
			 rs.close(); 
		}
		if(cs!=null)
		{
			cs.close();
		}
		if(con!=null)
		{
			con.close();
		}
		
	}return resultQueryValue;
}

}
	
