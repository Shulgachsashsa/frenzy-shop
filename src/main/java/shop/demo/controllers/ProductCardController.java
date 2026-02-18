package shop.demo.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import shop.demo.dto.ProductCardRequest;
import shop.demo.services.ProductCardService;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductCardController {
     private final ProductCardService productCardService;

    @GetMapping
    public ResponseEntity<List<ProductCardRequest>> getAllProducts() {
        List<ProductCardRequest> cards = productCardService.getAllProductCards();
        return ResponseEntity.ok(cards);
    }

    @GetMapping("/{article}")
    public ResponseEntity<ProductCardRequest> getProductByArticle(@PathVariable Long generalProductId) {
        ProductCardRequest card = productCardService.getProductCardById(generalProductId);
        return ResponseEntity.ok(card);
    }
}
