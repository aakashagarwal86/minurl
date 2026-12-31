package aakashagarwal86.minifyurl.dto.requst;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MinifyUrlRequest {
    @NotEmpty private String url;
}
