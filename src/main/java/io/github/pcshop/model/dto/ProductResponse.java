package io.github.pcshop.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.pcshop.model.enums.FormFactor;
import io.github.pcshop.model.enums.LaptopSize;
import io.github.pcshop.model.enums.ProductType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductResponse {

    private UUID id;
    private String series;
    private String manufacturer;
    private BigDecimal price;
    private Integer stock;
    private ProductType type;

    private FormFactor formFactor;

    private LaptopSize laptopSize;

    private BigDecimal diagonal;

    private Integer capacityGb;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
