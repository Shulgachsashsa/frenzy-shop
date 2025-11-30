// ProductsQuantityRepository.java
package shop.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import shop.demo.entity.ProductsQuantity;

@Repository
public interface ProductsQuantityRepository extends JpaRepository<ProductsQuantity, Long> {
    Optional<ProductsQuantity> findByGeneralProduct_GeneralProductId(Long generalProductId);
}