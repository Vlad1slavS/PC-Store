package io.github.pcshop.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("MONITOR")
@Getter
@Setter
public class Monitor extends BaseProduct {
    @Column(precision = 5, scale = 1)
    private BigDecimal diagonal;
}
