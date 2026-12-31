package aakashagarwal86.minifyurl.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class Base62EncoderTest {

    @InjectMocks private Base62Encoder base62Encoder;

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

    @Test
    void givenZero_whenDecodingBase62_thenGetZero() {
        Assertions.assertEquals(0, base62Encoder.fromBase62("0"));
    }

    @Test
    void givenSingleDigit_whenDecodingBase62_thenGetDigit() {
        Assertions.assertEquals(5, base62Encoder.fromBase62("5"));
    }

    @Test
    void given1c_whenDecodingBase62_thenGet100() {
        Assertions.assertEquals(100, base62Encoder.fromBase62("1c"));
    }

    @Test
    void givenZ_whenDecodingBase62_thenGet61() {
        Assertions.assertEquals(61, base62Encoder.fromBase62("z"));
    }

    @Test
    void given10_whenDecodingBase62_thenGet62() {
        Assertions.assertEquals(62, base62Encoder.fromBase62("10"));
    }

    @Test
    void givenRoundTrip_whenDecodingBase62_thenGetOriginalValue() {
        int num = 123456;
        String base62 = base62Encoder.toBase62(num);
        Assertions.assertEquals(num, base62Encoder.fromBase62(base62));
    }

    @Test
    void givenInvalidChar_whenDecodingBase62_thenThrow() {
        Assertions.assertThrows(
                IllegalArgumentException.class, () -> base62Encoder.fromBase62("1!"));
    }
}
