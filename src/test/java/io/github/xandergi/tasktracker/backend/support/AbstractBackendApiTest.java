package io.github.xandergi.tasktracker.backend.support;

import io.github.xandergi.tasktracker.backend.config.PostgresTestConfig;
import io.github.xandergi.tasktracker.backend.service.EmailNotificationPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@Import(PostgresTestConfig.class)
@ActiveProfiles("test")
@AutoConfigureMockMvc
public abstract class AbstractBackendApiTest {

    @Autowired
    protected MockMvc mockMvc;

    @MockitoBean
    protected EmailNotificationPublisher emailNotificationPublisher;
}