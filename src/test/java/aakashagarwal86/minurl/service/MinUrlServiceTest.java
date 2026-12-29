package aakashagarwal86.minurl.service;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import aakashagarwal86.minurl.repository.MinifiedUrlRepository;
import aakashagarwal86.minurl.utils.Base62Encoder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class MinUrlServiceTest {

    @Spy
    private Base62Encoder base62Encoder;

    @Mock
    private MinifiedUrlRepository minifiedUrlRepository;

    @InjectMocks
    private MinimizeUrlService service;

    @Test
    void givenAUrl_whenMinimizing_thenGetResult() {
        MinimizeUrlRequest request = new MinimizeUrlRequest("https://www.google.com");
        MinimizeUrlResponse response = service.minimizeUrl(request);
        Assertions.assertNotNull(response);
        Assertions.assertEquals("1mTa3i", response.getShortUrl());
        Mockito.verify(minifiedUrlRepository, Mockito.times(1)).save(Mockito.any());
    }
}
