package aakashagarwal86.minurl.service;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import aakashagarwal86.minurl.utils.Base62Encoder;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MinimizeUrlService {

    private final Base62Encoder base62Encoder;

    public MinimizeUrlResponse minimizeUrl(MinimizeUrlRequest request) {
        String minimizedUrl = getShortCode(request.getUrl());
        return new MinimizeUrlResponse(minimizedUrl);
    }

    private String getShortCode(@NotEmpty String url) {
        int hash = Math.abs(url.hashCode());
        return base62Encoder.toBase62(hash);
    }
}
