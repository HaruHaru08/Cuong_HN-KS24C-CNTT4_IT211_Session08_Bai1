package com.example.it211_session08_bai01.aspect;

import com.example.it211_session08_bai01.model.entity.InventoryLog;
import com.example.it211_session08_bai01.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("execution(* com.example.it211_session08_bai01.service.*.stockIn(..)) && args(sku, quantity, username, role)")
    public void logStockIn(String sku, int quantity, String username, String role) {
        String detail = String.format("[%s] - User: %s performed Stock-In successfully. Quantity changed: %d",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                username, quantity);
        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_IN")
                .detail(detail)
                .build();
        inventoryLogRepository.save(log);
    }

    @AfterReturning("execution(* com.example.it211_session08_bai01.service.*.stockOut(..)) && args(sku, quantity, username, role)")
    public void logStockOut(String sku, int quantity, String username, String role) {
        String detail = String.format("[%s] - User: %s performed Stock-Out successfully. Quantity changed: %d",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                username, quantity);
        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_OUT")
                .detail(detail)
                .build();
        inventoryLogRepository.save(log);
    }
}