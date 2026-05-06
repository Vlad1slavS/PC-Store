package io.github.pcshop.model.dto;

import io.github.pcshop.exception.ProductValidationException;
import io.github.pcshop.mapper.ProductMapper;
import io.github.pcshop.model.entity.BaseProduct;
import io.github.pcshop.model.entity.Monitor;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
public class MonitorRequest extends ProductRequest {

    @NotNull(message = "Диагональ обязательна для заполнения")
    @DecimalMin(value = "0.0", inclusive = false, message = "Диагональ должна быть больше 0")
    private BigDecimal diagonal;

    @Override
    public BaseProduct toEntity() {
        Monitor monitor = new Monitor();
        super.copyBaseFields(monitor);
        monitor.setDiagonal(this.diagonal);
        return monitor;
    }

    @Override
    public void updateEntity(BaseProduct entity, ProductMapper mapper) {
        mapper.updateBaseFields(this, entity);
        if (entity instanceof Monitor monitor) {
            monitor.setDiagonal(this.diagonal);
        } else {
            throw new ProductValidationException("Несоответствие типов товара при обновлении");
        }
    }
}
