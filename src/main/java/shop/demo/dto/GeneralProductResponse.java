package shop.demo.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class GeneralProductResponse {
    private Long generalProductId;
    private String color;
    private String sizeProduct;
    private BigDecimal price;
    private Long productId; 
}