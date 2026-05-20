package com.example.studentmanagement;

import static org.hamcrest.Matchers.hasSize;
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

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class StudentManagementApplicationTests {

	@Autowired
	private MockMvc mockMvc;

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

		mockMvc.perform(post("/api/students")
				.contentType(MediaType.APPLICATION_JSON)
				.content(createStudentJson))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.firstName").value("Sara"));

		mockMvc.perform(get("/api/students"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)));

		mockMvc.perform(get("/api/students/1"))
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

		mockMvc.perform(put("/api/students/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content(updateStudentJson))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.lastName").value("El Mansouri"))
				.andExpect(jsonPath("$.department").value("Data Science"));

		mockMvc.perform(delete("/api/students/1"))
				.andExpect(status().isNoContent());

		mockMvc.perform(get("/api/students/1"))
				.andExpect(status().isNotFound());
	}
}
