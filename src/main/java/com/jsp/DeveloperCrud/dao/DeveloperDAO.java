package com.jsp.DeveloperCrud.dao;

import java.util.List; 

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import com.jsp.DeveloperCrud.entity.Developer;
import com.jsp.DeveloperCrud.util.JPAUtil;

public class DeveloperDAO {
	
//	static EntityManager em = JPAUtil.getEm();
//	
//	public static void save(Developer d) {
//		em.getTransaction().begin();
//		em.persist(d);
//		em.getTransaction().commit();
//	}
//	
//	
//	public static List<Developer> getList() {
//		Query q = em.createQuery("From Developer");
//		
//		return q.getResultList();
//	}
//	
//	public static void updateDeveloper(int id, String name) {
//		Developer d2 = em.find(Developer.class, id);
//		d2.setName(name);
//		em.getTransaction().begin();
//		em.merge(d2);
//		em.getTransaction().commit();
//	}
//	
//	public static void deleteById(int id) {
//		
//		Developer d4 = em.find(Developer.class, id);
//		em.getTransaction().begin();
//		em.remove(d4);
//		em.getTransaction().commit();
//	}
	
	
	
	
		 // save 
	public static void  save(Developer d) {
		EntityManager em = JPAUtil.getEm();
		
		em.getTransaction().begin();
		em.persist(d);
		em.getTransaction().commit();
		em.close();	
		}
	
	
	//----------------------------------------------------------------------------------
	// login 
	
	public static Developer login(String email, String password) {

	    EntityManager em = JPAUtil.getEm();

	    TypedQuery<Developer> q =
	            em.createQuery(
	                    "SELECT d FROM Developer d WHERE d.email=:e AND d.password=:p",
	                    Developer.class);

	    q.setParameter("e", email);
	    q.setParameter("p", password);

	    List<Developer> list = q.getResultList();

	    em.close();

	    if(list.isEmpty()) {
	        return null;
	    }

	    return list.get(0);
	}
	
	
	//---------------------------------------------------------------------------------------
	// getAll
	
	public static List<Developer> getAll() {

        EntityManager em = JPAUtil.getEm();

        TypedQuery<Developer> q =
                em.createQuery("SELECT d FROM Developer d", Developer.class);

        List<Developer> list = q.getResultList();

        em.close();

        return list;
        
	}
	
	
	//--------------------------------------------------------------------------------------
	
	// getby id
	
	public static Developer getByid(int id) {
		
		EntityManager em = JPAUtil.getEm();
		
		Developer d = em.find(Developer.class, id) ;
		
		em.close();
		
		return d ;
		
	}
	
	
	//------------------------------------------------------------------------------------
	// update
	
	public static void update(Developer d) {
		EntityManager em = JPAUtil.getEm() ;
		
		em.getTransaction().begin();
		em.merge(d) ;
		em.getTransaction().commit();
		em.close();
	}
	
	
	
	//--------------------------------------------------------------
	//delete
	
	public static void delete(int id) {

	    EntityManager em = JPAUtil.getEm();

	    Developer d =
	            em.find(Developer.class, id);

	    if(d != null) {

	        em.getTransaction().begin();

	        em.remove(d);

	        em.getTransaction().commit();
	    }

	    em.close();
	}
	
	
	
	//-----------------------------------------------------------------------------
	
	public static List<Developer> searchByName(String name) {

	    EntityManager em = JPAUtil.getEm();

	    TypedQuery<Developer> q =
	            em.createQuery(
	                    "FROM Developer d WHERE LOWER(d.name) LIKE LOWER(:name)",
	                    Developer.class);

	    q.setParameter("name", "%" + name + "%");

	    List<Developer> list = q.getResultList();

	    em.close();

	    return list;
	}
	


}
