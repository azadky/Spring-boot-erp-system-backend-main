package org.kilicmarble.erp.domain.product;

import jakarta.persistence.*;
import org.kilicmarble.erp.domain.AbstractAuditingEntity;

import java.io.Serializable;
import java.util.Objects;

@Entity
public class ProductVariantAttribute extends AbstractAuditingEntity<Long> implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String value;

    @ManyToOne
    @JoinColumn(name = "product_variant_id", nullable = false)
    private ProductVariant productVariant;

    @Override
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProductVariantAttribute that = (ProductVariantAttribute) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "ProductVariantAttribute{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", value='" + value + '\'' +
                ", productVariant=" + productVariant +
                '}';
    }
}
