package io.github.pcshop.model.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("HARD_DRIVE")
@Getter
@Setter
public class HardDrive extends BaseProduct {
    private Integer capacityGb;
}
