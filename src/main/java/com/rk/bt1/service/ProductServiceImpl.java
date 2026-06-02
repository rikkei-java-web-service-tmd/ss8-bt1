package com.rk.bt1.service;

import com.rk.bt1.dto.InventoryInspectResponse;
import com.rk.bt1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {
        int updated = productRepository.increaseQuantity(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Product not found");
        }
    }

    @Override
    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {
        int updated = productRepository.decreaseQuantity(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Insufficient stock or product not found");
        }
    }

    @Override
    public InventoryInspectResponse inspectInventory(
            String username,
            String role
    ) {
        long totalProducts = productRepository.count();
        long totalQuantity = productRepository.getTotalQuantity();
        double totalValue = productRepository.getTotalValue();

        return InventoryInspectResponse.builder()
                .totalProducts(totalProducts)
                .totalQuantity(totalQuantity)
                .totalValue(totalValue)
                .build();
    }

    @Override
    public void deleteProduct(
            Long id,
            String username,
            String role
    ) {
        productRepository.deleteById(id);
    }
}