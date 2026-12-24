package aakashagarwal86.minurl.controller;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/minimize")
public class MinUrlController {
    @PostMapping
    public ResponseEntity<MinimizeUrlResponse> minimize(@RequestBody @Valid MinimizeUrlRequest request) {
        return ResponseEntity.ok(new MinimizeUrlResponse(""));
    }
}
