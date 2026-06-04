package com.jsp.DeveloperCrud.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


@Entity
public class Developer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id ;
	
	private String name ;
	private String email ;
    private String password;
	private String position ;
	private int  yogExp ;
	
	
	public Developer() {
		
	}


	public Developer(String name, String email, String password, String position, int yogExp) {
		super();
		this.name = name;
		this.email = email;
		this.password = password ;
		this.position = position;
		this.yogExp = yogExp;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getPosition() {
		return position;
	}


	public void setPosition(String position) {
		this.position = position;
	}


	public int getYogExp() {
		return yogExp;
	}


	public void setYogExp(int yogExp) {
		this.yogExp = yogExp;
	}


	@Override
	public String toString() {
		return "Developer [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", position="
				+ position + ", yogExp=" + yogExp + "]";
	}
	
	
	
	


	
	
	
	
	
	
	
	
	

}
