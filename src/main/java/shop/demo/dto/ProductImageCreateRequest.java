package shop.demo.dto;

import lombok.Data;

@Data
public class ProductImageCreateRequest {
    private Long productId;
    private String minioFileName;
}