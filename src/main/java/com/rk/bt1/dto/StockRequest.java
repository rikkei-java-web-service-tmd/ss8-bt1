package com.rk.bt1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockRequest {

    @NotBlank(message = "SKU must not be blank")
    private String sku;

    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;
}