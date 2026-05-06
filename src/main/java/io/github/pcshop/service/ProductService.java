package io.github.pcshop.service;

import io.github.pcshop.exception.ProductNotFoundException;
import io.github.pcshop.exception.ProductValidationException;
import io.github.pcshop.mapper.ProductMapper;
import io.github.pcshop.model.dto.ProductRequest;
import io.github.pcshop.model.dto.ProductResponse;
import io.github.pcshop.model.entity.BaseProduct;
import io.github.pcshop.model.enums.ProductType;
import io.github.pcshop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    /**
     * Поиск товаров по типу
     * @param productType - тип товара
     * @return - page с ProductResponse
     */
    public Page<ProductResponse> findAllByType(ProductType productType, Pageable pagable) {
        return productRepository.findAllByType(productType, pagable)
                .map(productMapper::toResponse);
    }

    /**
     * Создание нового товара
     * @param productRequest - DTO для создания
     * @return - сохраненная сущность
     */
    @Transactional
    public ProductResponse create(ProductRequest productRequest) {
        BaseProduct product = productRequest.toEntity();
        return productMapper.toResponse(productRepository.save(product));
    }

    /**
     * Обновление данных существующего товара
     * @param id - идентификатор товара
     * @param request - DTO с новыми данными
     * @return - обновленная сущность
     */
    @Transactional
    public ProductResponse update(UUID id, ProductRequest request) {
        BaseProduct product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        if (!product.getType().equals(request.getType())) {
            throw new ProductValidationException("Нельзя изменить тип существующего товара");
        }
        request.updateEntity(product, productMapper);
        return productMapper.toResponse(productRepository.save(product));
    }


    /**
     * Поиск товара по id
     * @param id - id товара
     * @return - найденный товар или ошибка
     */
    public ProductResponse findById(UUID id) {
        BaseProduct product = productRepository.findById(id).orElseThrow(
                () -> new ProductNotFoundException(id)
        );
        return productMapper.toResponse(product);
    }

    /**
     * Удаление товара по id
     * @param id - id товара
     */
    @Transactional
    public void delete(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }


}
