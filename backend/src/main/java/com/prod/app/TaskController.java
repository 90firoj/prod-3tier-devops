package com.prod.app;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TaskController {
	@GetMapping("/health")
	public Map<String, String> health() {
            return Map.of("status", "UP", "tier", "backend");
	}


	@GetMapping("/tasks")
	public List> getTasks() {
	    return List.of(
			    Map.of("id", "1", "title", "Provision AWS VPC & EKS via Terraform"),
			    Map.of("id", "2", "title", "Configure Jenkins via Ansible"),
			    Map.of("id", "3", "title", "Deploy 3-Tier App to EKS");
	}
}

