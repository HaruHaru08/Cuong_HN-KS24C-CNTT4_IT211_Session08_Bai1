package com.example.it211_session08_bai01.service;

import java.util.Map;

public interface ProductService {
    void stockIn(String sku, int quantity, String username, String role);

    void stockOut(String sku, int quantity, String username, String role);

    Map<String, Object> inspectInventory(String username, String role);

    void deleteProduct(Long id, String username, String role);
}
