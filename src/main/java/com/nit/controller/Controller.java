package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.dto.ApplicationUserDataRequest;
import com.nit.service.ApplicaionService;

@RestController
public class Controller 
{
	@Autowired
	private ApplicaionService applicaionService;
	
	
	@PostMapping("/data")
	public String userInfo(@RequestBody ApplicationUserDataRequest audr)
	{
		String insertToDb = applicaionService.insertToDb(audr);
		return insertToDb;
	}

}
