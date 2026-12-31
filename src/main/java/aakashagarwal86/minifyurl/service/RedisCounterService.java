package aakashagarwal86.minifyurl.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisCounterService {

    @Value("app.redis.counter.key")
    private String counterKey;

    private final StringRedisTemplate stringRedisTemplate;

    public int incrementAndReadCounter() {
        Long counter = stringRedisTemplate.opsForValue().increment(counterKey, 1L);
        return counter.intValue();
    }
}
