package io.github.pcshop.model.entity;

import io.github.pcshop.model.enums.LaptopSize;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("LAPTOP")
@Getter
@Setter
public class Laptop extends BaseProduct {
    @Enumerated(EnumType.STRING)
    private LaptopSize laptopSize;
}

