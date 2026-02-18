package shop.demo.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GeneralProductInfo {
    private Long generalProductId; 
    private String color;
    private String sizeProduct;
    private BigDecimal price;
    private Integer quantity; 
}