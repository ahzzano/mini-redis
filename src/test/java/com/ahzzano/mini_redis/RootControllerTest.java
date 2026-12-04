package com.ahzzano.mini_redis;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(RootController.class)
class RootControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void rootReturnsOk() throws Exception {
		mockMvc.perform(get("/")).andExpect(status().isOk()).andExpect(content().string("OK"));
	}

	@Test
	void healthReturnsOk() throws Exception {
		mockMvc.perform(get("/health")).andExpect(status().isOk()).andExpect(content().string("OK"));
	}
}
