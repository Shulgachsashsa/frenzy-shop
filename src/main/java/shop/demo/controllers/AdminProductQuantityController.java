package shop.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;
import shop.demo.dto.ProductQuantityCreateRequest;
import shop.demo.entity.ProductsQuantity;
import shop.demo.services.AdminProductService;

@RestController
@RequestMapping("/api/admin/products-quantity")
@AllArgsConstructor
public class AdminProductQuantityController {
    
    private final AdminProductService adminProductService;

    @PostMapping
    public ResponseEntity<ProductsQuantity> createProductQuantity(@RequestBody ProductQuantityCreateRequest request) {
        try {
            ProductsQuantity productQuantity = adminProductService.createProductQuantity(request);
            return ResponseEntity.ok(productQuantity);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}