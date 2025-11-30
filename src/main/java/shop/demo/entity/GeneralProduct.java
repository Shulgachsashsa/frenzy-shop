package shop.demo.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "general_products")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GeneralProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "general_product_id")
    private Long generalProductId;

    @Column(name = "color", length = 25)
    private String color;

    @Column(name = "size_product", length = 50)
    private String sizeProduct;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @OneToMany(mappedBy = "generalProduct", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductsQuantity> productsQuantities = new ArrayList<>();

}