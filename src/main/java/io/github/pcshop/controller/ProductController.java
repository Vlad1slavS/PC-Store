package io.github.pcshop.controller;

import io.github.pcshop.model.dto.ProductRequest;
import io.github.pcshop.model.dto.ProductResponse;
import io.github.pcshop.model.enums.ProductType;
import io.github.pcshop.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/type/{type}")
    @Operation(summary = "Получить товары по типу (с пагинацией)")
    public Page<ProductResponse> getAllByType(@PathVariable ProductType type, Pageable pageable) {
        return productService.findAllByType(type, pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Добавить нового товара")
    public ProductResponse create(@Valid @RequestBody ProductRequest product) {
        return productService.create(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить существующий товар")
    public ProductResponse update(@PathVariable UUID id,
                                  @Valid @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить товар по id")
    public ProductResponse findById(@PathVariable UUID id) {
        return productService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить товар по id")
    public void delete(@PathVariable UUID id) {
        productService.delete(id);
    }

}
