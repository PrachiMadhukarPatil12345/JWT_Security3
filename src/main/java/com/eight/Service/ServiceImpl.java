package com.eight.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.eight.entity.Worker;
import com.eight.repository.WorkerRepo;



@Service
public class ServiceImpl implements Service2
{
	@Autowired
	WorkerRepo workerRepo;
	
	
	@Autowired
	BCryptPasswordEncoder encoder;

	
	@Override
	public Worker createWorker(Worker worker) 
	{
		
		
		
		if(worker.getUsername()!= null && worker.getUsername().startsWith("hari") )
			{
			worker.setRole("ADMIN");
			}
		else
		{
			worker.setRole("USER");
		}  
		
		worker.setPassword(encoder.encode(worker.getPassword() ) ); 
		
		 Worker save = workerRepo.save(worker);
		 
		 return save;
		 
	}

	
}
