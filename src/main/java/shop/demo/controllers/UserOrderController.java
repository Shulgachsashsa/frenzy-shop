package shop.demo.controllers;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import shop.demo.dto.OrderRequest;
import shop.demo.dto.OrderResponse;
import shop.demo.services.OrderService;

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class UserOrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestBody OrderRequest orderRequest,
            Principal principal) {
        
        String username = principal.getName();
        OrderResponse response = orderService.createOrder(orderRequest.getTotalPrice(), username);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user")
    public ResponseEntity<List<OrderResponse>> getUserOrders(Principal principal) {
        String username = principal.getName();
        List<OrderResponse> responses = orderService.getUserOrders(username);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long orderId) {
        OrderResponse response = orderService.getOrderById(orderId);
        return ResponseEntity.ok(response);
    }
}