package aakashagarwal86.minurl.service;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import aakashagarwal86.minurl.dto.requst.MinimizeUrlRequest;
import aakashagarwal86.minurl.dto.response.MinimizeUrlResponse;
import aakashagarwal86.minurl.entity.MinifiedUrl;
import aakashagarwal86.minurl.repository.MinifiedUrlRepository;
import aakashagarwal86.minurl.utils.Base62Encoder;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class MinUrlServiceTest {

    @Spy private Base62Encoder base62Encoder;

    @Mock private MinifiedUrlRepository minifiedUrlRepository;

    @Mock private RedisCounterService redisCounterService;

    @InjectMocks private MinimizeUrlService service;

    @Test
    void givenAUrl_whenMinimizing_thenGetResult() {
        int counter = 100;
        when(redisCounterService.incrementAndReadCounter()).thenReturn(counter);
        MinimizeUrlRequest request = new MinimizeUrlRequest("https://www.google.com");
        MinimizeUrlResponse response = service.minimizeUrl(request);
        Assertions.assertNotNull(response);
        Assertions.assertEquals(base62Encoder.toBase62(counter), response.getShortUrl());
        Mockito.verify(minifiedUrlRepository, Mockito.times(1)).save(Mockito.any());
    }

    @Test
    void givenExistingShortUrl_whenFindingOriginal_thenReturnsUrl() {
        String shortUrl = "1aBc2";
        String originalUrl = "https://www.google.com";
        MinifiedUrl minifiedUrl = new MinifiedUrl();
        minifiedUrl.setMinimizedUrl(shortUrl);
        minifiedUrl.setUrl(originalUrl);

        when(minifiedUrlRepository.findById(shortUrl)).thenReturn(Optional.of(minifiedUrl));

        String result = service.findOriginalUrl(shortUrl);

        Assertions.assertEquals(originalUrl, result);
        verify(minifiedUrlRepository).findById(shortUrl);
    }

    @Test
    void givenNonExistingShortUrl_whenFindingOriginal_thenThrowsException() {
        String shortUrl = "xyz12";

        when(minifiedUrlRepository.findById(shortUrl)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                IllegalArgumentException.class, () -> service.findOriginalUrl(shortUrl));
        verify(minifiedUrlRepository).findById(shortUrl);
    }

    @Test
    void givenShortUrlWithSpecialCharacters_whenFindingOriginal_thenReturnsUrl() {
        String shortUrl = "9#xY2";
        String originalUrl = "https://sub.example.com/path?query=value&foo=bar";

        MinifiedUrl minifiedUrl = new MinifiedUrl();
        minifiedUrl.setMinimizedUrl(shortUrl);
        minifiedUrl.setUrl(originalUrl);

        when(minifiedUrlRepository.findById(shortUrl)).thenReturn(Optional.of(minifiedUrl));

        String result = service.findOriginalUrl(shortUrl);

        Assertions.assertEquals(originalUrl, result);
    }

    @Test
    void givenShortUrl_whenFindingOriginal_thenVerifiesRepositoryCall() {
        String shortUrl = "Abc12";
        String originalUrl = "https://www.example.com";

        MinifiedUrl minifiedUrl = new MinifiedUrl();
        minifiedUrl.setMinimizedUrl(shortUrl);
        minifiedUrl.setUrl(originalUrl);

        when(minifiedUrlRepository.findById(shortUrl)).thenReturn(Optional.of(minifiedUrl));

        service.findOriginalUrl(shortUrl);

        verify(minifiedUrlRepository, times(1)).findById(shortUrl);
    }
}
