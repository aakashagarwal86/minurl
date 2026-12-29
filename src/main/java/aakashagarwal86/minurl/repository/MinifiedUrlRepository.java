package aakashagarwal86.minurl.repository;

import aakashagarwal86.minurl.entity.MinifiedUrl;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MinifiedUrlRepository extends JpaRepository<MinifiedUrl, String> {
}
