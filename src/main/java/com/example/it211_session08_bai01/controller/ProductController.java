package com.example.it211_session08_bai01.controller;

import com.example.it211_session08_bai01.model.dto.request.StockRequest;
import com.example.it211_session08_bai01.model.dto.response.ApiDataResponse;
import com.example.it211_session08_bai01.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<ApiDataResponse<Void>> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {
        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok(ApiDataResponse.<Void>builder()
                .success(true).message("Stock-in thành công").httpStatus(HttpStatus.OK).build());
    }

    @PostMapping("/stock-out")
    public ResponseEntity<ApiDataResponse<Void>> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {
        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok(ApiDataResponse.<Void>builder()
                .success(true).message("Stock-out thành công").httpStatus(HttpStatus.OK).build());
    }

    @GetMapping("/inspect")
    public ResponseEntity<ApiDataResponse<Map<String, Object>>> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        Map<String, Object> data = productService.inspectInventory(username, role);
        return ResponseEntity.ok(ApiDataResponse.<Map<String, Object>>builder()
                .success(true).message("Kiểm kê thành công").data(data).httpStatus(HttpStatus.OK).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id) {
        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok(ApiDataResponse.<Void>builder()
                .success(true).message("Xóa sản phẩm thành công").httpStatus(HttpStatus.OK).build());
    }
}