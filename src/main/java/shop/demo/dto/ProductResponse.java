package shop.demo.dto;

import lombok.Data;

@Data
public class ProductResponse {
    private Long productId;
    private String productName;
    private String brand;
    private String category;
}