package shop.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;
import shop.demo.dto.ProductImageCreateRequest;
import shop.demo.entity.ProductImage;
import shop.demo.services.AdminProductService;

@RestController
@RequestMapping("/api/admin/product-images")
@AllArgsConstructor
public class AdminProductImageController {
    
    private final AdminProductService adminProductService;

    @PostMapping
    public ResponseEntity<ProductImage> createProductImage(@RequestBody ProductImageCreateRequest request) {
        try {
            ProductImage productImage = adminProductService.createProductImage(request);
            return ResponseEntity.ok(productImage);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}