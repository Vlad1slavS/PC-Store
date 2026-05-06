package io.github.pcshop.model.dto;

import io.github.pcshop.exception.ProductValidationException;
import io.github.pcshop.mapper.ProductMapper;
import io.github.pcshop.model.entity.BaseProduct;
import io.github.pcshop.model.entity.Laptop;
import io.github.pcshop.model.enums.LaptopSize;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class LaptopRequest extends ProductRequest {
    @NotNull(message = "Размер экрана обязателен")
    private LaptopSize laptopSize;

    @Override
    public Laptop toEntity() {
        Laptop laptop = new Laptop();
        super.copyBaseFields(laptop);
        laptop.setLaptopSize(this.laptopSize);
        return laptop;
    }

    @Override
    public void updateEntity(BaseProduct entity, ProductMapper mapper) {
        mapper.updateBaseFields(this, entity);

        if (entity instanceof Laptop laptop) {
            laptop.setLaptopSize(this.laptopSize);
        } else {
            throw new ProductValidationException("Несоответствие типов товара при обновлении");
        }
    }
}
