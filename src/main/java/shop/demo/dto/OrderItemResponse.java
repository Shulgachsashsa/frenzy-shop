package shop.demo.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class OrderItemResponse {
    private Long orderItemId;
    private Integer quantity;
    private String productName;
    private String productBrand;
    private String color;
    private String size;
    private BigDecimal price;
}