package aakashagarwal86.minurl.controller;

import java.net.URI;
import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import aakashagarwal86.minurl.service.MinimizeUrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/minimize")
@RequiredArgsConstructor
public class MinUrlController {

    private final MinimizeUrlService minimizeUrlService;

    @PostMapping
    public ResponseEntity<MinimizeUrlResponse> minimize(@RequestBody @Valid MinimizeUrlRequest request) {
        return ResponseEntity.ok(minimizeUrlService.minimizeUrl(request));
    }

@GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl) {
        String originalUrl = minimizeUrlService.findOriginalUrl(shortUrl);
        return ResponseEntity.status(302).location(URI.create(originalUrl)).build();
    }
}
