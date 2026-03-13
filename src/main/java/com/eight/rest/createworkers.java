package com.eight.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.eight.Service.Service2;
import com.eight.entity.Worker;

@RestController
public class createworkers
{
	@Autowired
	Service2 service;
	
	@PostMapping("/create")
	public ResponseEntity<Worker> createworker(@RequestBody Worker worker)
	{
		Worker worker2 = service.createWorker(worker);
		
		return new ResponseEntity<Worker>(worker2, HttpStatus.ACCEPTED);
		
	}
}
