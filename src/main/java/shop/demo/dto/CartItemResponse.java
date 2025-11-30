package shop.demo.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemResponse {
    private Long cartItemId;
    private Long productId;
    private Long variantId;
    private String productName;
    private Double price;
    private Integer quantity;
    private String color;
    private String size;
    private String imageUrl;
    private Double totalPrice;
}