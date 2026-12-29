package aakashagarwal86.minurl.controller;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import aakashagarwal86.minurl.service.MinimizeUrlService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;

@WebMvcTest(MinUrlController.class)
@AutoConfigureRestTestClient
@ActiveProfiles("test")
public class MinUrlControllerTest {

    @Autowired private RestTestClient restTestClient;

    @MockitoBean private MinimizeUrlService minimizeUrlService;

    @Test
    void givenCorrectData_whenCreateNewMinUrl_thenShouldReturnMinUrl() {
        MinimizeUrlRequest request = new MinimizeUrlRequest("https://www.google.com");
        MinimizeUrlResponse response = new MinimizeUrlResponse("1mTa3i");
        Mockito.when(minimizeUrlService.minimizeUrl(Mockito.any())).thenReturn(response);

        restTestClient
                .post()
                .uri("/api/minimize")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(MinimizeUrlResponse.class);
    }

    @Test
    void givenNullUrl_whenCreateNewMinUrl_thenShouldReturnWith400() {
        MinimizeUrlRequest request = new MinimizeUrlRequest();
        restTestClient
                .post()
                .uri("/api/minimize")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus()
                .isBadRequest();
    }

    @Test
    void givenEmptyUrl_whenCreateNewMinUrl_thenShouldReturnWith400() {
        MinimizeUrlRequest request = new MinimizeUrlRequest("");
        restTestClient
                .post()
                .uri("/api/minimize")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus()
                .isBadRequest();
    }

    @Test
    void givenShortUrl_whenRedirect_thenReturns302ToOriginalUrl() {
        Mockito.when(minimizeUrlService.findOriginalUrl("abc"))
                .thenReturn("https://www.google.com");

        restTestClient.get().uri("/api/minimize/abc").exchange().expectStatus().isFound();
    }

    @Test
    void givenNonExistentShortUrl_whenRedirect_thenReturns404() {
        Mockito.when(minimizeUrlService.findOriginalUrl("unknown"))
                .thenThrow(new IllegalArgumentException("Short URL not found"));

        restTestClient
                .get()
                .uri("/api/minimize/unknown")
                .exchange()
                .expectStatus()
                .isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void givenEmptyShortUrl_whenRedirect_thenReturns404() {
        restTestClient
                .get()
                .uri("/api/minimize/")
                .exchange()
                .expectStatus()
                .isEqualTo(HttpStatus.NOT_FOUND);
    }
}
