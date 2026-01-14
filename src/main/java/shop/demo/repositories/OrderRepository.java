package shop.demo.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import shop.demo.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.user LEFT JOIN FETCH o.orderItems i LEFT JOIN FETCH i.productsQuantity pq LEFT JOIN FETCH pq.generalProduct gp LEFT JOIN FETCH gp.product")
    List<Order> findAllWithUserAndItems();
    
    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.user LEFT JOIN FETCH o.orderItems i LEFT JOIN FETCH i.productsQuantity pq LEFT JOIN FETCH pq.generalProduct gp LEFT JOIN FETCH gp.product WHERE o.orderId = :orderId")
    Optional<Order> findByIdWithUserAndItems(@Param("orderId") Long orderId);

}