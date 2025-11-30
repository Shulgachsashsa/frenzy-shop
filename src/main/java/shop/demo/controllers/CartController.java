package shop.demo.controllers;

import lombok.AllArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import shop.demo.dto.AddToCartRequest;
import shop.demo.dto.CartResponse;
import shop.demo.entity.User;
import shop.demo.exceptions.UserNotFoundException;
import shop.demo.services.CartService;

import shop.demo.repositories.UserRepository;

@RestController
@RequestMapping("/api/cart")
@AllArgsConstructor
public class CartController {
    private final CartService cartService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<CartResponse> getCart(@RequestHeader("Authorization") String token) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findUserByUsername(username).orElseThrow(() -> new UserNotFoundException());
        Long userId = user.getId();
        CartResponse cart = cartService.getCart(userId);
        return ResponseEntity.ok(cart);
    }

    // CartController.java
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody AddToCartRequest request,
            Authentication authentication) {
        try {
            String username = authentication.getName();
            User user = userRepository.findUserByUsername(username)
                    .orElseThrow(() -> new UserNotFoundException("User not found"));
            CartResponse cartResponse = cartService.addToCart(user.getId(), request);
            return ResponseEntity.ok(cartResponse);

        } catch (Exception e) {
            System.out.println("Ошибка добавления в корзину" + e);
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/item/{cartItemId}")
    public ResponseEntity<CartResponse> removeFromCart(
            @RequestHeader("Authorization") String token,
            @PathVariable Long cartItemId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findUserByUsername(username).orElseThrow(() -> new UserNotFoundException());
        Long userId = user.getId();
        CartResponse cart = cartService.removeFromCart(userId, cartItemId);
        return ResponseEntity.ok(cart);
    }

    @PutMapping("/item/{cartItemId}")
    public ResponseEntity<CartResponse> updateQuantity(
            @RequestHeader("Authorization") String token,
            @PathVariable Long cartItemId,
            @RequestParam Integer quantity) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findUserByUsername(username).orElseThrow(() -> new UserNotFoundException());
        Long userId = user.getId();
        CartResponse cart = cartService.updateQuantity(userId, cartItemId, quantity);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCart(@RequestHeader("Authorization") String token) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findUserByUsername(username).orElseThrow(() -> new UserNotFoundException());
        Long userId = user.getId();
        cartService.clearCart(userId);
        return ResponseEntity.ok().build();
    }
}