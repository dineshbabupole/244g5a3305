package com.AffordMed.Solution1;

import com.AffordMed.Solution1.dtos.Depot;
import com.AffordMed.Solution1.service.MaintenanceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api")
@SpringBootApplication
public class Solution1Application {
   	 @Autowired
     private MaintenanceService maintenenceService;
	public static void main(String[] args) {

		SpringApplication.run(Solution1Application.class, args);
	}
     @GetMapping("/sheduledList")
	 ResponseEntity<HashMap<String,Integer>> get(){
		   return ResponseEntity.ok(maintenenceService.schedule());
	 }
}
