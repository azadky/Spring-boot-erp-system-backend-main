package org.kilicmarble.erp.domain.product;

import jakarta.persistence.*;
import org.kilicmarble.erp.domain.AbstractAuditingEntity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class ProductVariant extends AbstractAuditingEntity<Long> implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = true, unique = true)
    private String sku;

    private String description;

    private boolean isConvertible;

    private boolean active;

    @ManyToOne
    @JoinColumn(name = "parent_variant_id")
    private ProductVariant parentVariant;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @OneToMany(mappedBy = "productVariant")
    private List<ProductVariantAttribute> attribute;

    @OneToMany(mappedBy = "productVariant")
    private List<ProductVariantImage> images = new ArrayList<>();

    @OneToMany(mappedBy = "productVariant")
    private List<ProductMeasurementUnitConversion> measurementUnitConversions = new ArrayList<>();


    public void addImage(ProductVariantImage image) {
        images.add(image);
    }

    public void removeImage(ProductVariantImage image) {
        images.remove(image);
    }

    public void addConversionRate(ProductMeasurementUnitConversion measurementUnitConversion) {
        measurementUnitConversions.add(measurementUnitConversion);
    }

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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isConvertible() {
        return isConvertible;
    }

    public void setConvertible(boolean convertible) {
        isConvertible = convertible;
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
        ProductVariant that = (ProductVariant) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "ProductVariant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", sku='" + sku + '\'' +
                ", description='" + description + '\'' +
                ", isConvertible=" + isConvertible +
                ", active=" + active +
                ", parentVariant=" + parentVariant +
                ", product=" + product +
                ", attribute=" + attribute +
                '}';
    }
}
