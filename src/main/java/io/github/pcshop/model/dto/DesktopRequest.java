package io.github.pcshop.model.dto;

import io.github.pcshop.exception.ProductValidationException;
import io.github.pcshop.mapper.ProductMapper;
import io.github.pcshop.model.entity.BaseProduct;
import io.github.pcshop.model.entity.Desktop;
import io.github.pcshop.model.enums.FormFactor;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class DesktopRequest extends ProductRequest {

    @NotNull(message = "Форм-фактор обязателен для заполнения")
    private FormFactor formFactor;

    @Override
    public Desktop toEntity() {
        Desktop desktop = new Desktop();
        super.copyBaseFields(desktop);
        desktop.setFormFactor(this.formFactor);
        return desktop;
    }

    @Override
    public void updateEntity(BaseProduct entity, ProductMapper mapper) {
        mapper.updateBaseFields(this, entity);
        if (entity instanceof Desktop desktop) {
            desktop.setFormFactor(this.formFactor);
        } else {
            throw new ProductValidationException("Несоответствие типов товара при обновлении");
        }
    }
}

