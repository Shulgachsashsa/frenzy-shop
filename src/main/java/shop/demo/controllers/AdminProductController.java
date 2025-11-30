package shop.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;
import shop.demo.dto.ProductCreateRequest;
import shop.demo.dto.ProductResponse;
import shop.demo.entity.Product;
import shop.demo.services.AdminProductService;

@RestController
@RequestMapping("/api/admin/products")
@AllArgsConstructor
public class AdminProductController {
    
    private final AdminProductService adminProductService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductCreateRequest request) {
        try {
            Product product = adminProductService.createProduct(request);
            ProductResponse response = new ProductResponse();
            response.setProductId(product.getProductId());
            response.setProductName(product.getProductName());
            response.setBrand(product.getBrand());
            response.setCategory(product.getCategory());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long productId) {
        try {
            adminProductService.deleteProduct(productId);
            return ResponseEntity.ok().body("Товар успешно удален");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Ошибка удаления товара: " + e.getMessage());
        }
    }
}