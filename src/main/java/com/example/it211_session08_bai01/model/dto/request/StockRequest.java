package com.example.it211_session08_bai01.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class StockRequest {
    @NotBlank(message = "SKU không được để trống")
    private String sku;
    @Min(value = 1, message = "Số lượng phải lớn hơn 0")
    private Integer quantity;
}
