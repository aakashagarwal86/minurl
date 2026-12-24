package aakashagarwal86.minurl.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class Base62EncoderTest {

    @InjectMocks
    private Base62Encoder base62Encoder;

    @Test
    void givenValidValue_whenEncodingBase62_thenGetResult() {
        String base62 = base62Encoder.toBase62(100);
        Assertions.assertEquals("1c", base62);
    }

    @Test
    void givenZeroValue_whenEncodingBase62_thenGetEmptyResult() {
        String base62 = base62Encoder.toBase62(0);
        Assertions.assertEquals("0", base62);
    }

    @Test
    void givenNegativeValue_whenEncodingBase62_thenGetEmptyResult() {
        String base62 = base62Encoder.toBase62(-1);
        Assertions.assertEquals("0", base62);
    }
}
