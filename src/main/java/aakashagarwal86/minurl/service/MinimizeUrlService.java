package aakashagarwal86.minurl.service;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import aakashagarwal86.minurl.entity.MinifiedUrl;
import aakashagarwal86.minurl.repository.MinifiedUrlRepository;
import aakashagarwal86.minurl.utils.Base62Encoder;
import jakarta.validation.constraints.NotEmpty;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MinimizeUrlService {

    private final MinifiedUrlRepository minifiedUrlRepository;
    private final Base62Encoder base62Encoder;
    private final RedisCounterService redisCounterService;

    public String findOriginalUrl(String shortUrl) {
        MinifiedUrl minifiedUrl =
                minifiedUrlRepository
                        .findById(shortUrl)
                        .orElseThrow(() -> new IllegalArgumentException("Short URL not found"));
        return minifiedUrl.getUrl();
    }

    public MinimizeUrlResponse minimizeUrl(MinimizeUrlRequest request) {
        MinifiedUrl minifiedUrl = getMinifiedUrl(request);
        minifiedUrlRepository.save(minifiedUrl);
        return new MinimizeUrlResponse(minifiedUrl.getMinimizedUrl());
    }

    private MinifiedUrl getMinifiedUrl(MinimizeUrlRequest request) {
        String minimizedUrl = getShortCode(request.getUrl());
        MinifiedUrl minifiedUrl = new MinifiedUrl();
        minifiedUrl.setMinimizedUrl(minimizedUrl);
        minifiedUrl.setUrl(request.getUrl());
        minifiedUrl.setCreatedAt(Instant.now());
        minifiedUrl.setExpiryAt(Instant.now().plus(30, ChronoUnit.DAYS));
        return minifiedUrl;
    }

    private String getShortCode(@NotEmpty String url) {
        int counter = redisCounterService.incrementAndReadCounter();
        return base62Encoder.toBase62(counter);
    }
}
