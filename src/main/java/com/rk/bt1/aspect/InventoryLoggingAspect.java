package com.rk.bt1.aspect;

import com.rk.bt1.entity.InventoryLog;
import com.rk.bt1.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class InventoryLoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("""
        execution(* com.rk.bt1.service.ProductService.stockIn(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_IN")
                .detail("User: " + username +
                        " performed STOCK_IN successfully. Quantity changed: " + quantity)
                .build();

        inventoryLogRepository.save(log);
    }

    @AfterReturning("""
        execution(* com.rk.bt1.service.ProductService.stockOut(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_OUT")
                .detail("User: " + username +
                        " performed STOCK_OUT successfully. Quantity changed: " + quantity)
                .build();

        inventoryLogRepository.save(log);
    }
}