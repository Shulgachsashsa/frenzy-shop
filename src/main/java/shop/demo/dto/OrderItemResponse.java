package shop.demo.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class OrderItemResponse {
    private Long productId;
    private String productName;
    private Integer quantity;
    private BigDecimal price;
    private String color;
    private String size;
}