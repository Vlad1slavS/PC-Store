package io.github.pcshop.model.entity;

import io.github.pcshop.model.enums.FormFactor;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("DESKTOP")
@Getter
@Setter
public class Desktop extends BaseProduct {

    @Enumerated(EnumType.STRING)
    private FormFactor formFactor;
}
