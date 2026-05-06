package io.github.pcshop.exception;

import java.util.UUID;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(UUID id) {
        super("Товар не найден с id: " + id);
    }
}
