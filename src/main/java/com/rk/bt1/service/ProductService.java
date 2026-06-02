package com.rk.bt1.service;

import com.rk.bt1.dto.InventoryInspectResponse;

public interface ProductService {

    void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    );

    void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    );

    InventoryInspectResponse inspectInventory(
            String username,
            String role
    );

    void deleteProduct(
            Long id,
            String username,
            String role
    );
}