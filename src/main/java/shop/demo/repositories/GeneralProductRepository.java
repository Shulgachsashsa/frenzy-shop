package shop.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import shop.demo.entity.GeneralProduct;

@Repository
public interface GeneralProductRepository extends JpaRepository<GeneralProduct, Long> {}