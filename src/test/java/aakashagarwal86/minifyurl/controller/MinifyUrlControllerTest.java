package aakashagarwal86.minifyurl.controller;

import aakashagarwal86.minifyurl.dto.requst.MinifyUrlRequest;
import aakashagarwal86.minifyurl.dto.response.MinifyUrlResponse;
import aakashagarwal86.minifyurl.service.MinifyUrlService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;

@WebMvcTest(MinifyUrlController.class)
@AutoConfigureRestTestClient
public class MinifyUrlControllerTest {

    @Autowired private RestTestClient restTestClient;

    @MockitoBean private MinifyUrlService minifyUrlService;

    @Test
    void givenCorrectData_whenCreateNewMinifyUrl_thenShouldReturnMinifyUrl() {
        MinifyUrlRequest request = new MinifyUrlRequest("https://www.google.com");
        MinifyUrlResponse response = new MinifyUrlResponse("1mTa3i");
        Mockito.when(minifyUrlService.minimizeUrl(Mockito.any())).thenReturn(response);

        restTestClient
                .post()
                .uri("/api/minimize")
                .accept(MediaType.APPLICATION_JSON)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(MinifyUrlResponse.class);
    }

    @Test
    void givenNullUrl_whenCreateNewMinifyUrl_thenShouldReturnWith400() {
        MinifyUrlRequest request = new MinifyUrlRequest();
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
    void givenEmptyUrl_whenCreateNewMinifyUrl_thenShouldReturnWith400() {
        MinifyUrlRequest request = new MinifyUrlRequest("");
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
        Mockito.when(minifyUrlService.findOriginalUrl("abc")).thenReturn("https://www.google.com");

        restTestClient.get().uri("/api/minimize/abc").exchange().expectStatus().isFound();
    }

    @Test
    void givenNonExistentShortUrl_whenRedirect_thenReturns404() {
        Mockito.when(minifyUrlService.findOriginalUrl("unknown"))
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
