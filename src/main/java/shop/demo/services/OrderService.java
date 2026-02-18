package shop.demo.services;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import shop.demo.dto.OrderItemResponse;
import shop.demo.dto.OrderResponse;
import shop.demo.entity.*;
import shop.demo.repositories.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductsQuantityRepository productsQuantityRepository;

    @Transactional
    public OrderResponse createOrder(BigDecimal totalPrice, String username) {
        User user = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        Cart cart = cartRepository.findByUserIdWithItems(user.getId())
                .orElseThrow(() -> new RuntimeException("Cart not found for user: " + username));

        if (cart.getCartItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        BigDecimal cartTotal = calculateCartTotal(cart);
        if (totalPrice != null && totalPrice.compareTo(cartTotal) != 0) {
            throw new RuntimeException("Сумма заказа не совпадает с суммой корзины");
        }

        Order order = new Order();
        order.setTotalPrice(cartTotal);
        order.setCreatedAt(LocalDateTime.now());
        order.setStateOfOrder("PROCESSING");
        order.setUser(user);

        List<OrderItem> orderItems = cart.getCartItems().stream()
                .map(cartItem -> {
                    ProductsQuantity pq = productsQuantityRepository.findById(
                            cartItem.getProductsQuantity().getProductQuantityId())
                            .orElseThrow(() -> new RuntimeException(
                                    "Product quantity not found: "
                                            + cartItem.getProductsQuantity().getProductQuantityId()));

                    if (pq.getQuantity() < cartItem.getQuantity()) {
                        throw new RuntimeException(
                                "Insufficient quantity for product: " +
                                        pq.getGeneralProduct().getProduct().getProductName() +
                                        ". Available: " + pq.getQuantity() +
                                        ", requested: " + cartItem.getQuantity());
                    }

                    pq.setQuantity(pq.getQuantity() - cartItem.getQuantity());
                    productsQuantityRepository.save(pq);
                    OrderItem orderItem = new OrderItem();
                    orderItem.setQuantity(cartItem.getQuantity());
                    orderItem.setProductsQuantity(pq);
                    orderItem.setOrder(order);

                    return orderItem;
                })
                .collect(Collectors.toList());

        order.setOrderItems(orderItems);
        Order savedOrder = orderRepository.save(order);
        cartItemRepository.deleteAll(cart.getCartItems());
        cart.getCartItems().clear();
        cartRepository.save(cart);
        return convertToOrderResponse(savedOrder);
    }


    private BigDecimal calculateCartTotal(Cart cart) {
        return cart.getCartItems().stream()
                .map(item -> BigDecimal.valueOf(item.getPrice()).multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long orderId) {
        Order order = orderRepository.findByIdWithUserAndItems(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        return convertToOrderResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getUserOrders(Long userId) {
        List<Order> orders = orderRepository.findAllWithUserAndItems().stream()
                .filter(order -> order.getUser().getId().equals(userId))
                .collect(Collectors.toList());

        return orders.stream()
                .map(this::convertToOrderResponse)
                .collect(Collectors.toList());
    }

    private OrderResponse convertToOrderResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setTotalPrice(order.getTotalPrice());
        response.setStateOfOrder(order.getStateOfOrder());
        response.setCreatedAt(order.getCreatedAt());
        response.setUsername(order.getUser().getUsername());
        response.setEmail(order.getUser().getEmail());
        List<OrderItemResponse> itemResponses = order.getOrderItems().stream()
                .map(orderItem -> {
                    OrderItemResponse itemResponse = new OrderItemResponse();
                    itemResponse
                            .setProductId(orderItem.getProductsQuantity().getGeneralProduct().getGeneralProductId());
                    itemResponse.setProductName(
                            orderItem.getProductsQuantity().getGeneralProduct().getProduct().getProductName());
                    itemResponse.setQuantity(orderItem.getQuantity());
                    itemResponse.setPrice(orderItem.getProductsQuantity().getGeneralProduct().getPrice());
                    itemResponse.setColor(orderItem.getProductsQuantity().getGeneralProduct().getColor());
                    itemResponse.setSize(orderItem.getProductsQuantity().getGeneralProduct().getSizeProduct());
                    return itemResponse;
                })
                .collect(Collectors.toList());

        response.setOrderItems(itemResponses);
        return response;
    }

    public User findUserById(Long id) {
        return userRepository.findUserById(id)
                .orElseThrow(() -> new UsernameNotFoundException(Long.toString(id)));
    }

    @Transactional(readOnly = true)
    public Long getUserIdByUsername(String username) {
        User user = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        return user.getId();
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getUserOrders(String username) {
        User user = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        List<Order> orders = orderRepository.findAllWithUserAndItems().stream()
                .filter(order -> order.getUser().getId().equals(user.getId()))
                .collect(Collectors.toList());

        return orders.stream()
                .map(this::convertToOrderResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponse updateOrderStatus(Long orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + orderId));

        if (!isValidStatus(newStatus)) {
            throw new RuntimeException("Invalid order status: " + newStatus);
        }

        order.setStateOfOrder(newStatus);
        Order updatedOrder = orderRepository.save(order);
        return convertToOrderResponse(updatedOrder);
    }

    private boolean isValidStatus(String status) {
        return List.of("PROCESSING", "SHIPPED", "DELIVERED", "CANCELLED", "PENDING")
                .contains(status);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAllWithUserAndItems();
        return orders.stream()
                .map(this::convertToOrderResponse)
                .collect(Collectors.toList());
    }
}