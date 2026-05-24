package com.example.it211_session08_bai01.service.impl;

import com.example.it211_session08_bai01.repository.ProductRepository;
import com.example.it211_session08_bai01.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);
        if (updated == 0) throw new RuntimeException("Không tìm thấy sản phẩm với SKU: " + sku);
    }

    @Override
    public void stockOut(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);
        if (updated == 0) throw new RuntimeException("Stock-out thất bại: không đủ hàng hoặc SKU không tồn tại");
    }

    @Override
    public Map<String, Object> inspectInventory(String username, String role) {
        Long totalQuantity = productRepository.getTotalQuantity();
        Double totalValue = productRepository.getTotalValue();
        Map<String, Object> result = new HashMap<>();
        result.put("totalQuantity", totalQuantity);
        result.put("totalValue", totalValue);
        return result;
    }

    @Override
    public void deleteProduct(Long id, String username, String role) {
        productRepository.deleteById(id);
    }
}
