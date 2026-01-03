package guru.qa.niffler.controller;


import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class CategoriesControllerTest {

    private static final WireMockServer wiremock = new WireMockServer(
            WireMockConfiguration.options()
                    .dynamicPort()
                    .globalTemplating(true)
    );

    @BeforeAll
    static void beforeAll() {
        wiremock.start();
        WireMock.configureFor("127.0.0.1", wiremock.port());
    }

    @AfterAll
    static void afterAll() {
        wiremock.stop();
    }

    @DynamicPropertySource
    static void registerProps(org.springframework.test.context.DynamicPropertyRegistry registry) {
        registry.add("niffler-spend.base-uri",
                () -> "http://127.0.0.1:" + wiremock.port());
    }

    @Autowired
    private MockMvc mockMvc;

    @Test
    void categoriesListShouldBeReturnedForCurrentUser() throws Exception {
        final String fixtureUser = "bee";

        wiremock.stubFor(WireMock.get(urlPathEqualTo("/internal/categories/all"))
                .withQueryParam("username", equalTo(fixtureUser))
                .withQueryParam("excludeArchived", equalTo("false"))
                .willReturn(okJson("""
                        [
                          {"id":"{{randomValue type='UUID'}}","name":"Веселье","username":"{{request.query.username}}","archived":false},
                          {"id":"{{randomValue type='UUID'}}","name":"Магазины","username":"{{request.query.username}}","archived":true}
                        ]
                        """)));

        mockMvc.perform(get("/api/categories/all")
                        .with(jwt().jwt(c -> c.claim("sub", fixtureUser)))
                        .param("excludeArchived", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value(fixtureUser))
                .andExpect(jsonPath("$[0].name").value("Веселье"))
                .andExpect(jsonPath("$[0].archived").value(false))
                .andExpect(jsonPath("$[1].username").value(fixtureUser))
                .andExpect(jsonPath("$[1].name").value("Магазины"))
                .andExpect(jsonPath("$[1].archived").value(true));
    }
}