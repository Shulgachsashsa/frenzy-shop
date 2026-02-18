package shop.demo.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.demo.dto.AddToCartRequest;
import shop.demo.dto.CartItemResponse;
import shop.demo.dto.CartResponse;
import shop.demo.entity.*;
import shop.demo.repositories.*;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductsQuantityRepository productsQuantityRepository;
    private final UserRepository userRepository;
    private final GeneralProductRepository generalProductRepository;

    @Transactional
    public CartResponse getCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        List<CartItemResponse> items = cart.getCartItems().stream()
                .map(this::convertToCartItemResponse)
                .collect(Collectors.toList());

        Double totalAmount = items.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();

        Integer totalItems = items.stream()
                .mapToInt(CartItemResponse::getQuantity)
                .sum();

        return new CartResponse(cart.getCartId(), items, totalAmount, totalItems);
    }

    @Transactional
    public CartResponse addToCart(Long userId, AddToCartRequest request) {
        Cart cart = getOrCreateCart(userId);

        ProductsQuantity productQuantity = productsQuantityRepository
                .findByGeneralProduct_GeneralProductId(request.getVariantId())
                .orElseThrow(() -> {
                    return new RuntimeException("Вариант товара не найден");
                });

        if (productQuantity.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Недостаточно товара в наличии");
        }

        CartItem existingItem = cartItemRepository
                .findByCartIdAndProductQuantityId(cart.getCartId(), productQuantity.getProductQuantityId()) 
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
            cartItemRepository.save(existingItem);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProductsQuantity(productQuantity);
            newItem.setQuantity(request.getQuantity());
            GeneralProduct generalProduct = productQuantity.getGeneralProduct();
            Product product = generalProduct.getProduct();
            newItem.setProductName(product.getProductName());
            newItem.setPrice(generalProduct.getPrice().doubleValue());
            newItem.setColor(generalProduct.getColor());
            newItem.setSize(generalProduct.getSizeProduct());
            String imageUrl = product.getImages().isEmpty() ? "" : product.getImages().get(0).getMinioFileName();
            newItem.setImageUrl(imageUrl);
            cartItemRepository.save(newItem);
        }

        return getCart(userId);
    }

    @Transactional
    public CartResponse removeFromCart(Long userId, Long cartItemId) {
        Cart cart = getOrCreateCart(userId);
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Элемент корзины не найден"));

        if (!item.getCart().getCartId().equals(cart.getCartId())) {
            throw new RuntimeException("Нельзя удалить чужой товар из корзины");
        }

        cartItemRepository.delete(item);
        return getCart(userId);
    }

    @Transactional
    public CartResponse updateQuantity(Long userId, Long cartItemId, Integer quantity) {
        if (quantity <= 0) {
            return removeFromCart(userId, cartItemId);
        }

        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Элемент корзины не найден"));

        if (item.getProductsQuantity().getQuantity() < quantity) {
            throw new RuntimeException("Недостаточно товара в наличии");
        }

        item.setQuantity(quantity);
        cartItemRepository.save(item);
        return getCart(userId);
    }

    @Transactional
    public void clearCart(Long userId) {
        Cart cart = getOrCreateCart(userId);
        cartItemRepository.deleteByCartId(cart.getCartId());
    }

    private Cart getOrCreateCart(Long userId) {
        return cartRepository.findByUserIdWithItems(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
    }

    private CartItemResponse convertToCartItemResponse(CartItem item) {
        Double totalPrice = item.getPrice() * item.getQuantity();
        return new CartItemResponse(
                item.getCartItemId(),
                item.getProductsQuantity().getGeneralProduct().getProduct().getProductId(),
                item.getProductsQuantity().getProductQuantityId(),
                item.getProductName(),
                item.getPrice(),
                item.getQuantity(),
                item.getColor(),
                item.getSize(),
                item.getImageUrl(),
                totalPrice);
    }
}