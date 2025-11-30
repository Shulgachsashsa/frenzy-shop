package shop.demo.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import shop.demo.dto.OrderResponse;
import shop.demo.dto.OrderItemResponse;
import shop.demo.entity.Order;
import shop.demo.entity.OrderItem;
import shop.demo.entity.ProductsQuantity;
import shop.demo.repositories.OrderRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class OrderService {
    
    private final OrderRepository orderRepository;

    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAllWithUserAndItems();
        
        return orders.stream()
                .map(this::toOrderResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse getOrderById(Long orderId) {
        Order order = orderRepository.findByIdWithUserAndItems(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        return toOrderResponse(order);
    }

    @Transactional
    public void updateOrderStatus(Long orderId, String stateOfOrder) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        order.setStateOfOrder(stateOfOrder);
        orderRepository.save(order);
    }

    private OrderResponse toOrderResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setTotalPrice(order.getTotalPrice());
        response.setStateOfOrder(order.getStateOfOrder());
        response.setCreatedAt(order.getCreatedAt());
        
        if (order.getUser() != null) {
            response.setCustomerName(order.getUser().getUsername());
            response.setCustomerEmail(order.getUser().getEmail());
        }
        
        List<OrderItemResponse> items = order.getOrderItems().stream()
                .map(this::toOrderItemResponse)
                .collect(Collectors.toList());
        response.setItems(items);
        return response;
    }

    private OrderItemResponse toOrderItemResponse(OrderItem item) {
        OrderItemResponse response = new OrderItemResponse();
        response.setOrderItemId(item.getOrderItemId());
        response.setQuantity(item.getQuantity());
        
        ProductsQuantity pq = item.getProductsQuantity();
        if (pq != null && pq.getGeneralProduct() != null) {
            var gp = pq.getGeneralProduct();
            if (gp.getProduct() != null) {
                response.setProductName(gp.getProduct().getProductName());
                response.setProductBrand(gp.getProduct().getBrand());
            }
            response.setColor(gp.getColor());
            response.setSize(gp.getSizeProduct());
            response.setPrice(gp.getPrice());
        }
        
        return response;
    }
}