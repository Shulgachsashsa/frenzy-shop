package shop.demo.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import shop.demo.dto.GeneralProductInfo;
import shop.demo.dto.ProductCardRequest;
import shop.demo.entity.Product;
import shop.demo.repositories.ProductRepository;

@Service
@Transactional(readOnly = true)
public class ProductCardService {

    private final ProductRepository productRepo;
    private final MinioService minioService;

    public ProductCardService(ProductRepository productRepo, MinioService minioService) {
        this.productRepo = productRepo;
        this.minioService = minioService;
    }

    public List<ProductCardRequest> getAllProductCards() {
        List<Product> products = productRepo.findAllWithImages();
        return products.stream()
                .map(this::toProductCardDTO)
                .collect(Collectors.toList());
    }

    public ProductCardRequest getProductCardById(Long productId) {
        Product product = productRepo.findByIdWithImagesAndGeneralProducts(productId)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));
        return toProductCardDTO(product);
    }

    private ProductCardRequest toProductCardDTO(Product p) {
        List<String> imageUrls = p.getImages().stream()
                .map(img -> "/api/files/download/" + img.getMinioFileName())
                .collect(Collectors.toList());

        List<GeneralProductInfo> variants = p.getGeneralProducts().stream()
                .map(gp -> {
                    Integer totalQuantity = gp.getProductsQuantities().stream()
                            .mapToInt(pq -> pq.getQuantity() != null ? pq.getQuantity() : 0)
                            .sum();
                    
                    return GeneralProductInfo.builder()
                            .generalProductId(gp.getGeneralProductId())
                            .color(gp.getColor())
                            .sizeProduct(gp.getSizeProduct())
                            .price(gp.getPrice())
                            .quantity(totalQuantity)
                            .build();
                })
                .collect(Collectors.toList());

        return ProductCardRequest.builder()
                .productId(p.getProductId())
                .productName(p.getProductName())
                .brand(p.getBrand())
                .category(p.getCategory())
                .imageUrls(imageUrls)
                .variants(variants)
                .build();
    }
}