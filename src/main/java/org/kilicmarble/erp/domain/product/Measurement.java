package org.kilicmarble.erp.domain.product;

import jakarta.persistence.*;
import org.kilicmarble.erp.domain.AbstractAuditingEntity;
import org.kilicmarble.erp.enums.MeasurementTypeEnum;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Entity
public class Measurement extends AbstractAuditingEntity<Long> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private MeasurementTypeEnum measurementType;

    private String value;

    @ManyToOne
    @JoinColumn(name = "measurement_unit_id")
    private MeasurementUnit measurementUnit;

    private int priority;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Measurement that = (Measurement) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Measurement{" +
                "id=" + id +
                ", measurementType=" + measurementType +
                ", value='" + value + '\'' +
                ", measurementUnit=" + measurementUnit +
                ", order=" + priority +
                '}';
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MeasurementTypeEnum getMeasurementType() {
        return measurementType;
    }

    public void setMeasurementType(MeasurementTypeEnum measurementType) {
        this.measurementType = measurementType;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public MeasurementUnit getMeasurementUnit() {
        return measurementUnit;
    }

    public void setMeasurementUnit(MeasurementUnit measurementUnit) {
        this.measurementUnit = measurementUnit;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }
}
