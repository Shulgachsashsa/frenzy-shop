package shop.demo.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import shop.demo.dto.*;
import shop.demo.entity.*;
import shop.demo.repositories.*;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
@Transactional
public class AdminProductService {

    private final ProductRepository productRepository;
    private final GeneralProductRepository generalProductRepository;
    private final ProductsQuantityRepository productsQuantityRepository;
    private final ProductImageRepository productImageRepository;
    private final MinioService minioService;

    public Product createProduct(ProductCreateRequest request) {
        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setBrand(request.getBrand());
        product.setCategory(request.getCategory());

        return productRepository.save(product);
    }

    public GeneralProduct createGeneralProduct(GeneralProductCreateRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        GeneralProduct generalProduct = new GeneralProduct();
        generalProduct.setProduct(product);
        generalProduct.setColor(request.getColor());
        generalProduct.setSizeProduct(request.getSizeProduct());
        generalProduct.setPrice(request.getPrice());
        return generalProductRepository.save(generalProduct);
    }

    public ProductsQuantity createProductQuantity(ProductQuantityCreateRequest request) {
        GeneralProduct generalProduct = generalProductRepository.findById(request.getGeneralProductId())
                .orElseThrow(() -> new RuntimeException("General product not found"));

        ProductsQuantity productQuantity = new ProductsQuantity();
        productQuantity.setGeneralProduct(generalProduct);
        productQuantity.setQuantity(request.getQuantity());
        return productsQuantityRepository.save(productQuantity);
    }

    public ProductImage createProductImage(ProductImageCreateRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        ProductImage productImage = new ProductImage();
        productImage.setProduct(product);
        productImage.setMinioFileName(request.getMinioFileName());
        productImage.setUploadDate(LocalDateTime.now());
        productImage.setIsPrimary(false);
        return productImageRepository.save(productImage);
    }

    
    @Transactional
    public void deleteProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));

        productImageRepository.deleteAll(product.getImages());
        productRepository.delete(product);
    }
}