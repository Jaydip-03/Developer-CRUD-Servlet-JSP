package com.jsp.DeveloperCrud.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
	
	private JPAUtil() {
		
	}

	
//	public static EntityManager getEm() {
//		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jsp");
//		EntityManager em = emf.createEntityManager();
//		return em;
//		
//	}
	
	
	private static final EntityManagerFactory emf = 
			             Persistence.createEntityManagerFactory("jsp") ;
	
	
	public static EntityManager  getEm() {
		return  emf.createEntityManager() ;
	}
}
