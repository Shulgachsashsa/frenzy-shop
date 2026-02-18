package shop.demo.dto;

import lombok.Data;

@Data
public class OrderStatusUpdateRequest {
    private String stateOfOrder;
}