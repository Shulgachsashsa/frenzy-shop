package shop.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;
import shop.demo.dto.GeneralProductCreateRequest;
import shop.demo.dto.GeneralProductResponse;
import shop.demo.entity.GeneralProduct;
import shop.demo.services.AdminProductService;

@RestController
@RequestMapping("/api/admin/general-products")
@AllArgsConstructor
public class AdminGeneralProductController {

    private final AdminProductService adminProductService;

    @PostMapping
    public ResponseEntity<GeneralProductResponse> createGeneralProduct(
            @RequestBody GeneralProductCreateRequest request) {
        try {
            GeneralProduct generalProduct = adminProductService.createGeneralProduct(request);
            GeneralProductResponse response = new GeneralProductResponse();
            response.setGeneralProductId(generalProduct.getGeneralProductId());
            response.setColor(generalProduct.getColor());
            response.setSizeProduct(generalProduct.getSizeProduct());
            response.setPrice(generalProduct.getPrice());
            response.setProductId(generalProduct.getProduct().getProductId());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}