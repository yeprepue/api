package products_spring.api.services;

import products_spring.api.models.dto.ProductDto;

public interface ProductCommandService {

    void sendCreate(ProductDto dto);
}
