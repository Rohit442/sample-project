package com.example.demo;

import com.example.demo.controller.GreetingController;
import com.example.demo.dto.GreetingResponseDTO;
import com.example.demo.service.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreetingController.class)
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private GreetingService greetingService;

	@Test
	void testGetGreetingOracle() throws Exception {
		GreetingResponseDTO mockResponse = new GreetingResponseDTO("Hello from Mock Oracle", "Oracle SQL");
		when(greetingService.getGreeting("oracle")).thenReturn(mockResponse);

		mockMvc.perform(get("/api/v1/greet").param("type", "oracle"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Hello from Mock Oracle"))
				.andExpect(jsonPath("$.source").value("Oracle SQL"));
	}

	@Test
	void testGetGreetingMongo() throws Exception {
		GreetingResponseDTO mockResponse = new GreetingResponseDTO("Hello from Mock MongoDB", "MongoDB");
		when(greetingService.getGreeting("mongo")).thenReturn(mockResponse);

		mockMvc.perform(get("/api/v1/greet").param("type", "mongo"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Hello from Mock MongoDB"))
				.andExpect(jsonPath("$.source").value("MongoDB"));
	}

}
