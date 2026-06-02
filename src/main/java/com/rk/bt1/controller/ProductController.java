package com.rk.bt1.controller;

import com.rk.bt1.dto.InventoryInspectResponse;
import com.rk.bt1.dto.StockRequest;
import com.rk.bt1.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public String stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {

        productService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Stock in success";
    }

    @PostMapping("/stock-out")
    public String stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {

        productService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return "Stock out success";
    }

    @GetMapping("/inspect")
    public InventoryInspectResponse inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        return productService.inspectInventory(
                username,
                role
        );
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        productService.deleteProduct(
                id,
                username,
                role
        );

        return "Product deleted successfully";
    }
}