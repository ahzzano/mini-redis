package com.ahzzano.mini_redis;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

	@Operation(summary = "Root endpoint")
	@GetMapping("/")
	public String root() {
		return "OK";
	}

	@Operation(summary = "Health check")
	@GetMapping("/health")
	public String health() {
		return "OK";
	}
}
