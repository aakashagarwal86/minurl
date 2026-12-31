package aakashagarwal86.minifyurl.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.Instant;
import lombok.Data;

@Entity
@Data
public class MinifiedUrl {
    @Id private String minimizedUrl;
    private String url;
    private Instant createdAt;
    private Instant expiryAt;
}
