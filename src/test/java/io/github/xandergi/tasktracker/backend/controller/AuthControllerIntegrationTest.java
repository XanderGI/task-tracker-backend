package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.request.UserRequestDto;
import io.github.xandergi.tasktracker.backend.entity.User;
import io.github.xandergi.tasktracker.backend.repository.UserRepository;
import io.github.xandergi.tasktracker.backend.support.AbstractBackendApiTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Transactional
public class AuthControllerIntegrationTest extends AbstractBackendApiTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldSuccessRegisterUser() throws Exception {
        UserRequestDto requestDto = new UserRequestDto(
                "registration-test@example.com",
                "password123"
        );
        String requestJson = objectMapper.writeValueAsString(requestDto);

        MvcResult result = mockMvc.perform(post("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(header().exists(HttpHeaders.AUTHORIZATION))
                .andReturn();

        String authorization = result.getResponse().getHeader(HttpHeaders.AUTHORIZATION);
        assertThat(authorization).isNotNull().startsWith("Bearer ");

        String token = authorization.substring("Bearer ".length());
        assertThat(token).isNotBlank();

        assertThat(userRepository.findUserByEmail(requestDto.email())).isPresent();
    }

    @Test
    void shouldReturn409WhenUserAlreadyRegistered() throws Exception {
        User user = new User(
                "registration-test@example.com",
                "password123"
        );
        userRepository.saveAndFlush(user);

        assertThat(userRepository.count()).isEqualTo(1);

        UserRequestDto requestDto = new UserRequestDto(
                "registration-test@example.com",
                "password12345"
        );

        String requestJson = objectMapper.writeValueAsString(requestDto);

        mockMvc.perform(post("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("User with this email already exist, please, change email"));

        assertThat(userRepository.count()).isEqualTo(1);
    }

    @Test
    void shouldReturn400WhenSendIncorrectFormatRequest() throws Exception {
        String requestJson = """
                {
                  "password": "password123"
                }
                """;

        mockMvc.perform(post("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Email cannot be empty"));

        assertThat(userRepository.count()).isZero();
    }
}