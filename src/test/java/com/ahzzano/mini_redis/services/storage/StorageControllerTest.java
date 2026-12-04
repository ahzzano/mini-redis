package com.ahzzano.mini_redis.services.storage;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StorageController.class)
class StorageControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private StorageService storageService;

	@Test
	void postWithValidEntryReturnsNoContentAndStores() throws Exception {
		mockMvc.perform(post("/storage").contentType(MediaType.APPLICATION_JSON)
				.content("{\"key\":\"foo\",\"value\":\"bar\"}"))
				.andExpect(status().isNoContent());

		verify(storageService).put("foo", "bar");
	}

	@Test
	void postWithBlankKeyReturnsBadRequest() throws Exception {
		mockMvc.perform(post("/storage").contentType(MediaType.APPLICATION_JSON)
				.content("{\"key\":\"\",\"value\":\"bar\"}"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void postWithMissingKeyReturnsBadRequest() throws Exception {
		mockMvc.perform(post("/storage").contentType(MediaType.APPLICATION_JSON)
				.content("{\"value\":\"bar\"}"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void getReturnsPopulatedMapAsJson() throws Exception {
		when(storageService.dump()).thenReturn(Map.of("foo", "bar"));

		mockMvc.perform(get("/storage")).andExpect(status().isOk())
				.andExpect(content().json("{\"foo\":\"bar\"}"));
	}

	@Test
	void getReturnsEmptyMapAsJson() throws Exception {
		when(storageService.dump()).thenReturn(Map.of());

		mockMvc.perform(get("/storage")).andExpect(status().isOk())
				.andExpect(content().json("{}"));
	}
}
