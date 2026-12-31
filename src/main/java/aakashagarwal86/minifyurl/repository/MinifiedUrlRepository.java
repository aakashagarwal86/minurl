package aakashagarwal86.minifyurl.repository;

import aakashagarwal86.minifyurl.entity.MinifiedUrl;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MinifiedUrlRepository extends JpaRepository<MinifiedUrl, String> {}
