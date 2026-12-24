package aakashagarwal86.minurl.dto.requst;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MinimizeUrlRequest {
    @NotEmpty
    private String url;
}
