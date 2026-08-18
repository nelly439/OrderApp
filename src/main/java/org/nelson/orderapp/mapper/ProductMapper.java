package org.nelson.orderapp.mapper;

import org.nelson.orderapp.data.model.Product;
import org.nelson.orderapp.dto.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setProductId(product.getProductId());
        response.setProductName(product.getProductName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setCategory(product.getCategory());
        response.setQuantity(product.getQuantity());
        response.setAvailable(product.isAvailable());
        return response;

    }
}
