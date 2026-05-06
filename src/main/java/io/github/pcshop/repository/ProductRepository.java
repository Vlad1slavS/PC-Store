package io.github.pcshop.repository;

import io.github.pcshop.model.entity.BaseProduct;
import io.github.pcshop.model.enums.ProductType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<BaseProduct, UUID> {
    Page<BaseProduct> findAllByType(ProductType type, Pageable pageable);
}
