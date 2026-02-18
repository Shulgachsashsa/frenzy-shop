package shop.demo.dto;

import lombok.Data;

@Data
public class ProductQuantityCreateRequest {
    private Long generalProductId;
    private Integer quantity;
}