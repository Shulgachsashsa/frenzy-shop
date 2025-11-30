package shop.demo.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long orderId;
    private BigDecimal totalPrice;
    private String stateOfOrder;
    private LocalDateTime createdAt;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private List<OrderItemResponse> items;
}
