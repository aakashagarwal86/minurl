package aakashagarwal86.minurl.controller;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

@WebMvcTest(MinUrlController.class)
@AutoConfigureRestTestClient
public class MinUrlControllerTest {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void givenCorrectData_whenCreateNewMinUrl_thenShouldReturnMinUrl() {
        MinimizeUrlRequest request = new MinimizeUrlRequest("https://www.google.com");

        restTestClient.post()
                .uri("/api/minimize")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody(MinimizeUrlResponse.class);
    }

    @Test
    void givenNullUrl_whenCreateNewMinUrl_thenShouldReturnWith400() {
        MinimizeUrlRequest request = new MinimizeUrlRequest();
        restTestClient.post()
                .uri("/api/minimize")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void givenEmptyUrl_whenCreateNewMinUrl_thenShouldReturnWith400() {
        MinimizeUrlRequest request = new MinimizeUrlRequest("");
        restTestClient.post()
                .uri("/api/minimize")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus().isBadRequest();
    }
}
