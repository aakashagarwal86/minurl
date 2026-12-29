package aakashagarwal86.minurl.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.Instant;

@Entity
@Data
public class MinifiedUrl {
    @Id
    private String minimizedUrl;
    private String url;
    private Instant createdAt;
    private Instant expiryAt;
}
