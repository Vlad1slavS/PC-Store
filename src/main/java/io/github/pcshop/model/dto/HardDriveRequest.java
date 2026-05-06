package io.github.pcshop.model.dto;

import io.github.pcshop.exception.ProductValidationException;
import io.github.pcshop.mapper.ProductMapper;
import io.github.pcshop.model.entity.BaseProduct;
import io.github.pcshop.model.entity.HardDrive;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class HardDriveRequest extends ProductRequest {
    @NotNull(message = "Объем диска обязателен")
    private Integer capacityGb;

    @Override
    public HardDrive toEntity() {
        HardDrive hd = new HardDrive();
        super.copyBaseFields(hd);
        hd.setCapacityGb(this.capacityGb);
        return hd;
    }

    @Override
    public void updateEntity(BaseProduct entity, ProductMapper mapper) {
        mapper.updateBaseFields(this, entity);
        if (entity instanceof HardDrive hardDrive) {
            hardDrive.setCapacityGb(this.capacityGb);
        } else {
            throw new ProductValidationException("Несоответствие типов товара при обновлении");
        }
    }
}
