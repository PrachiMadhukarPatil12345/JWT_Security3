package com.eight.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity

public class Worker 
{
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Id
	
	private Integer id ;
	
	private String username ;
	
	private String password ;
	
	private String role ;
	
	
	
}
