package org.kilicmarble.erp.domain.product;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.kilicmarble.erp.domain.AbstractAuditingEntity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
public class ProductMeasurementUnitConversion extends AbstractAuditingEntity<Long> implements Serializable {

    private static final long SERIAL_VERSION = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private BigDecimal conversionFactor;

    @ManyToOne
    @JoinColumn(name = "from_measurement_unit_id")
    private MeasurementUnit fromMeasurementUnit;

    @ManyToOne
    @JoinColumn(name = "to_measurement_unit_id")
    private MeasurementUnit toMeasurementUnit;

    @ManyToOne
    @JoinColumn(name = "product_variant_id")
    private ProductVariant productVariant;

    @ManyToOne
    @JoinColumn(name = "intermediate_step_measurement_unit_id")
    private MeasurementUnit intermediateStep;

    @Override
    public Long getId() {
        return id;
    }

    public ProductMeasurementUnitConversion() {
    }

    public ProductMeasurementUnitConversion(Long id, BigDecimal conversionFactor, MeasurementUnit fromMeasurementUnit, MeasurementUnit toMeasurementUnit, ProductVariant productVariant, MeasurementUnit intermediateStep) {
        this.id = id;
        this.conversionFactor = conversionFactor;
        this.fromMeasurementUnit = fromMeasurementUnit;
        this.toMeasurementUnit = toMeasurementUnit;
        this.productVariant = productVariant;
        this.intermediateStep = intermediateStep;
    }

    @Override
    public String toString() {
        return "ProductMeasurementUnitConversion{" +
                "id=" + id +
                ", conversionFactor=" + conversionFactor +
                ", fromMeasurementUnit=" + fromMeasurementUnit +
                ", toMeasurementUnit=" + toMeasurementUnit +
                ", productVariant=" + productVariant +
                ", intermediateStep=" + intermediateStep +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProductMeasurementUnitConversion that = (ProductMeasurementUnitConversion) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getConversionFactor() {
        return conversionFactor;
    }

    public void setConversionFactor(BigDecimal conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public MeasurementUnit getFromMeasurementUnit() {
        return fromMeasurementUnit;
    }

    public void setFromMeasurementUnit(MeasurementUnit fromMeasurementUnit) {
        this.fromMeasurementUnit = fromMeasurementUnit;
    }

    public MeasurementUnit getToMeasurementUnit() {
        return toMeasurementUnit;
    }

    public void setToMeasurementUnit(MeasurementUnit toMeasurementUnit) {
        this.toMeasurementUnit = toMeasurementUnit;
    }

    public ProductVariant getProductVariant() {
        return productVariant;
    }

    public void setProductVariant(ProductVariant productVariant) {
        this.productVariant = productVariant;
    }

    public MeasurementUnit getIntermediateStep() {
        return intermediateStep;
    }

    public void setIntermediateStep(MeasurementUnit intermediateStep) {
        this.intermediateStep = intermediateStep;
    }
}
