package shop.demo.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ProductCardRequest {
    private Long productId;
    private String productName; 
    private String brand;       
    private String category;    
    private List<String> imageUrls; 
    private List<GeneralProductInfo> variants; 
}
