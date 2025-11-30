package shop.demo.dto;

import lombok.Data;

@Data
public class ProductCreateRequest {
    private String productName;
    private String brand;
    private String category;
}