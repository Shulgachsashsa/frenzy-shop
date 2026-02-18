package shop.demo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddToCartRequest {
    private Long productId;
    private Long variantId;
    private Integer quantity;
    private String size;
    private String color;
}