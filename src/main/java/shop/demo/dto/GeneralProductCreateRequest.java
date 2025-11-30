package shop.demo.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class GeneralProductCreateRequest {
    private Long productId;
    private String color;
    private String sizeProduct;
    private BigDecimal price;
}