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
    private String username;
    private String email;
    private List<OrderItemResponse> orderItems;
}
