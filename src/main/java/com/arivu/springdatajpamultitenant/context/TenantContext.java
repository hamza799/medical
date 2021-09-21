/*
 * package com.arivu.springdatajpamultitenant.context;
 * 
 * import org.springframework.stereotype.Component;
 * 
 * import com.arivu.springdatajpamultitenant.constant.
 * SpringDataJPAMultitenantConstants;
 * 
 * 
 * @Component public class TenantContext {
 * 
 * private static final ThreadLocal<String> currentTenant = new
 * ThreadLocal<String>(){
 * 
 * @Override protected String initialValue() { return
 * SpringDataJPAMultitenantConstants.DEFAULT_TENANT_ID; } };
 * 
 * public static void setCurrentTenant(String tenant) {
 * currentTenant.set(tenant); }
 * 
 * public static String getCurrentTenant() { return currentTenant.get(); }
 * 
 * public static void clear() { currentTenant.remove(); } }
 */