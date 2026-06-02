package com.rk.bt1.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryInspectResponse {

    private Long totalProducts;

    private Long totalQuantity;

    private Double totalValue;
}