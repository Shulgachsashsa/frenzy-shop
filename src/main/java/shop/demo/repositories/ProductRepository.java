package shop.demo.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import shop.demo.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    List<Product> findAll();

    @Query("""
            SELECT DISTINCT p FROM Product p
            LEFT JOIN FETCH p.images
            LEFT JOIN FETCH p.generalProducts gp
            LEFT JOIN FETCH gp.productsQuantities
            WHERE p.productId = :productId
            """)
    Optional<Product> findByIdWithImagesAndVariants(@Param("productId") Long productId);

    @Query("SELECT DISTINCT p FROM Product p LEFT JOIN FETCH p.images")
    List<Product> findAllWithImages();

    @Query("""
            SELECT DISTINCT p FROM Product p 
            LEFT JOIN FETCH p.images
            LEFT JOIN FETCH p.generalProducts
            WHERE p.productId = :productId
            """)
    Optional<Product> findByIdWithImagesAndGeneralProducts(@Param("productId") Long productId);
}