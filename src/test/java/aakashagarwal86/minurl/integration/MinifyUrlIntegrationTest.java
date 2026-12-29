package aakashagarwal86.minurl.integration;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import aakashagarwal86.minurl.entity.MinifiedUrl;
import aakashagarwal86.minurl.repository.MinifiedUrlRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.LazyInitializationExcludeFilter;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.Optional;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@ActiveProfiles("test")
public class MinifyUrlIntegrationTest {
    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private MinifiedUrlRepository minifiedUrlRepository;


    @BeforeEach
    void setup() {
        minifiedUrlRepository.deleteAll();
    }

    @Test
    void minifyUrlTest() {
        MinimizeUrlRequest request = new MinimizeUrlRequest("https://www.google.com");
        MinimizeUrlResponse responseBody = restTestClient.post()
                .uri("/api/minimize")
                .body(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody(MinimizeUrlResponse.class)
                .returnResult()
                .getResponseBody();

        Assertions.assertNotNull(responseBody);
        Assertions.assertEquals("1mTa3i", responseBody.getShortUrl());

        Optional<MinifiedUrl> byId = minifiedUrlRepository.findById(responseBody.getShortUrl());
        Assertions.assertTrue(byId.isPresent());
        Assertions.assertEquals("https://www.google.com", byId.get().getUrl());
    }
}
