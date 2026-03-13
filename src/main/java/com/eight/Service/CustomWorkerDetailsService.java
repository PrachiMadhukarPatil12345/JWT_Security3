package com.eight.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.eight.entity.Worker;
import com.eight.repository.WorkerRepo;

@Service
public class CustomWorkerDetailsService implements UserDetailsService
{
	@Autowired
	WorkerRepo workerRepo;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		Optional<Worker> findByUsernamee = workerRepo.findByUsername(username);
		
		if(findByUsernamee.isPresent()  )
		{
			Worker worker = findByUsernamee.get();
			
			return User.withUsername(worker.getUsername() )
		    .password(worker.getPassword() )
		    .roles(worker.getRole() )
		    .build();
		}
		
		else
		{
			throw new UsernameNotFoundException("Not Found");
		}
		
	}

}
