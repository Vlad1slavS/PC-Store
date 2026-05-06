package io.github.pcshop.model.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.pcshop.mapper.ProductMapper;
import io.github.pcshop.model.entity.BaseProduct;
import io.github.pcshop.model.enums.ProductType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = LaptopRequest.class, name = "LAPTOP"),
        @JsonSubTypes.Type(value = MonitorRequest.class, name = "MONITOR"),
        @JsonSubTypes.Type(value = DesktopRequest.class, name = "DESKTOP"),
        @JsonSubTypes.Type(value = HardDriveRequest.class, name = "HARD_DRIVE")
})
@Schema(
        oneOf = {LaptopRequest.class, MonitorRequest.class, DesktopRequest.class, HardDriveRequest.class},
        discriminatorProperty = "type"
)
public abstract class ProductRequest {
    @NotBlank(message = "Серийный номер обязателен")
    private String series;

    @NotBlank(message = "Производитель обязателен")
    private String manufacturer;

    @NotNull(message = "Цена обязательна")
    private BigDecimal price;

    @NotNull(message = "Количество обязательно")
    private Integer stock;

    @Schema(description = "Тип товара", example = "LAPTOP")
    @NotNull(message = "Тип обязателен")
    private ProductType type;

    public abstract BaseProduct toEntity();
    public abstract void updateEntity(BaseProduct entity, ProductMapper mapper);

    protected void copyBaseFields(BaseProduct entity) {
        entity.setSeries(this.series);
        entity.setManufacturer(this.manufacturer);
        entity.setPrice(this.price);
        entity.setStock(this.stock);
    }
}


