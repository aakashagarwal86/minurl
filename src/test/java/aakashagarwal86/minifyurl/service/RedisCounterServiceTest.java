package aakashagarwal86.minifyurl.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

@ExtendWith(MockitoExtension.class)
class RedisCounterServiceTest {

    @Mock private StringRedisTemplate stringRedisTemplate;

    @Mock private ValueOperations<String, String> valueOperations;

    @InjectMocks private RedisCounterService redisCounterService;

    @BeforeEach
    void setUp() {
        when(stringRedisTemplate.opsForValue()).thenReturn(valueOperations);
    }

    @Test
    void testIncrementCounter_WhenCounterExists_thenIncrementsByOne() {
        when(valueOperations.increment(any(), eq(1L))).thenReturn(5L);

        int result = redisCounterService.incrementAndReadCounter();

        assertEquals(5, result);
    }

    @Test
    void testIncrementCounter_WhenCounterNotFound_thenStartsAtOne() {
        when(valueOperations.increment(any(), eq(1L))).thenReturn(1L);

        int result = redisCounterService.incrementAndReadCounter();

        assertEquals(1, result);
    }

    @Test
    void testIncrementCounter_WhenCounterHasValue_thenReturnsCorrectValue() {
        when(valueOperations.increment(any(), eq(1L))).thenReturn(100L);

        int result = redisCounterService.incrementAndReadCounter();

        assertEquals(100, result);
    }
}
