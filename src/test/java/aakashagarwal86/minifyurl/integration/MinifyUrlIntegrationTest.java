package aakashagarwal86.minifyurl.integration;

import aakashagarwal86.minifyurl.dto.requst.MinifyUrlRequest;
import aakashagarwal86.minifyurl.dto.response.MinifyUrlResponse;
import aakashagarwal86.minifyurl.entity.MinifiedUrl;
import aakashagarwal86.minifyurl.repository.MinifiedUrlRepository;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class MinifyUrlIntegrationTest {
    @Autowired private RestTestClient restTestClient;

    @Autowired private MinifiedUrlRepository minifiedUrlRepository;

    @BeforeEach
    void setup() {
        minifiedUrlRepository.deleteAll();
    }

    //    @Test
    void minifyUrlTest() {
        MinifyUrlRequest request = new MinifyUrlRequest("https://www.google.com");
        MinifyUrlResponse responseBody =
                restTestClient
                        .post()
                        .uri("/api/minimize")
                        .body(request)
                        .exchange()
                        .expectStatus()
                        .isOk()
                        .expectBody(MinifyUrlResponse.class)
                        .returnResult()
                        .getResponseBody();

        Assertions.assertNotNull(responseBody);
        Assertions.assertEquals("1mTa3i", responseBody.getShortUrl());

        Optional<MinifiedUrl> byId = minifiedUrlRepository.findById(responseBody.getShortUrl());
        Assertions.assertTrue(byId.isPresent());
        Assertions.assertEquals("https://www.google.com", byId.get().getUrl());
    }
}
