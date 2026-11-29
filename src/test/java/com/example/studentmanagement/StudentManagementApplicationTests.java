package com.example.studentmanagement;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.mock.web.MockHttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class StudentManagementApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void contextLoads() {
	}

	@Test
	void crudEndpointsWork() throws Exception {
		String createStudentJson = """
				{
					"firstName": "Sara",
					"lastName": "Alaoui",
					"email": "sara.alaoui@example.com",
					"phone": "0600000000",
					"department": "Computer Science"
				}
				""";

		MockHttpServletResponse response = mockMvc.perform(post("/api/students")
				.contentType(MediaType.APPLICATION_JSON)
				.content(createStudentJson))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.firstName").value("Sara"))
				.andReturn().getResponse();
		long studentId = objectMapper.readTree(response.getContentAsByteArray()).get("id").asLong();
		assertThat(response.getHeader("Location")).endsWith("/api/students/" + studentId);

		mockMvc.perform(get("/api/students"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[*].email", hasItem("sara.alaoui@example.com")));

		mockMvc.perform(get("/api/students/{id}", studentId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.email").value("sara.alaoui@example.com"));

		String updateStudentJson = """
				{
					"firstName": "Sara",
					"lastName": "El Mansouri",
					"email": "sara.elmansouri@example.com",
					"phone": "0611111111",
					"department": "Data Science"
				}
				""";

		mockMvc.perform(put("/api/students/{id}", studentId)
				.contentType(MediaType.APPLICATION_JSON)
				.content(updateStudentJson))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.lastName").value("El Mansouri"))
				.andExpect(jsonPath("$.department").value("Data Science"));

		mockMvc.perform(delete("/api/students/{id}", studentId))
				.andExpect(status().isNoContent());

		mockMvc.perform(get("/api/students/{id}", studentId))
				.andExpect(status().isNotFound());

		mockMvc.perform(put("/api/students/{id}", studentId)
				.contentType(MediaType.APPLICATION_JSON)
				.content(updateStudentJson))
				.andExpect(status().isNotFound());

		mockMvc.perform(delete("/api/students/{id}", studentId))
				.andExpect(status().isNotFound());
	}
}
