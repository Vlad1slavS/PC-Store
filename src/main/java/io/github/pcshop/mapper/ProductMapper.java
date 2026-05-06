package io.github.pcshop.mapper;

import io.github.pcshop.model.dto.*;
import io.github.pcshop.model.entity.*;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {

    @SubclassMapping(source = Desktop.class, target = ProductResponse.class)
    @SubclassMapping(source = Laptop.class, target = ProductResponse.class)
    @SubclassMapping(source = Monitor.class, target = ProductResponse.class)
    @SubclassMapping(source = HardDrive.class, target = ProductResponse.class)
    ProductResponse toResponse(BaseProduct product);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateBaseFields(ProductRequest request, @MappingTarget BaseProduct product);
}

