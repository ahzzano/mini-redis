package com.ahzzano.mini_redis.services.storage;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/storage")
public class StorageController {

	private final StorageService storageService;

	public StorageController(StorageService storageService) {
		this.storageService = storageService;
	}

	@Operation(summary = "Store a key-value entry")
	@PostMapping
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void store(@Valid @RequestBody StorageEntryRequest request) {
		storageService.put(request.key(), request.value());
	}

	@Operation(summary = "Dump all stored key-value entries")
	@GetMapping
	public Map<String, String> dump() {
		return storageService.dump();
	}

	public record StorageEntryRequest(@NotBlank @Size(max = 256) String key, @NotNull @Size(max = 65536) String value) {
	}
}
