package aakashagarwal86.minifyurl.controller;

import aakashagarwal86.minifyurl.dto.requst.MinifyUrlRequest;
import aakashagarwal86.minifyurl.dto.response.MinifyUrlResponse;
import aakashagarwal86.minifyurl.service.MinifyUrlService;
import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/minimize")
@RequiredArgsConstructor
public class MinifyUrlController {

    private final MinifyUrlService minifyUrlService;

    @PostMapping
    public ResponseEntity<MinifyUrlResponse> minimize(
            @RequestBody @Valid MinifyUrlRequest request) {
        return ResponseEntity.ok(minifyUrlService.minimizeUrl(request));
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl) {
        String originalUrl = minifyUrlService.findOriginalUrl(shortUrl);
        return ResponseEntity.status(302).location(URI.create(originalUrl)).build();
    }
}
