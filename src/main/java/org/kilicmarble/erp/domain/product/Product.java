package org.kilicmarble.erp.domain.product;

import jakarta.persistence.*;
import org.kilicmarble.erp.domain.AbstractAuditingEntity;
import org.kilicmarble.erp.enums.ProductNatureEnum;
import org.kilicmarble.erp.enums.ProductTypeEnum;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "product")
public class Product extends AbstractAuditingEntity<Long> implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private ProductTypeEnum productType;

    @Enumerated(EnumType.STRING)
    private ProductNatureEnum productNature;

    private boolean active;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductVariant> productVariants;

    @ManyToMany(mappedBy = "products", fetch = FetchType.LAZY)
    private List<Category> categories = new ArrayList<Category>();

    @Override
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProductTypeEnum getProductType() {
        return productType;
    }

    public void setProductType(ProductTypeEnum productType) {
        this.productType = productType;
    }

    public ProductNatureEnum getProductNature() {
        return productNature;
    }

    public void setProductNature(ProductNatureEnum productNature) {
        this.productNature = productNature;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", productType=" + productType +
                ", productNature=" + productNature +
                ", active=" + active +
                ", productVariants=" + productVariants +
                '}';
    }
}
