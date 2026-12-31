package aakashagarwal86.minifyurl.service;

import aakashagarwal86.minifyurl.dto.requst.MinifyUrlRequest;
import aakashagarwal86.minifyurl.dto.response.MinifyUrlResponse;
import aakashagarwal86.minifyurl.entity.MinifiedUrl;
import aakashagarwal86.minifyurl.repository.MinifiedUrlRepository;
import aakashagarwal86.minifyurl.utils.Base62Encoder;
import jakarta.validation.constraints.NotEmpty;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MinifyUrlService {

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

    public MinifyUrlResponse minimizeUrl(MinifyUrlRequest request) {
        MinifiedUrl minifiedUrl = getMinifiedUrl(request);
        minifiedUrlRepository.save(minifiedUrl);
        return new MinifyUrlResponse(minifiedUrl.getMinimizedUrl());
    }

    private MinifiedUrl getMinifiedUrl(MinifyUrlRequest request) {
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
