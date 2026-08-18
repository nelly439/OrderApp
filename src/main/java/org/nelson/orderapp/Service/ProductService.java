package org.nelson.orderapp.Service;

import lombok.RequiredArgsConstructor;
import org.nelson.orderapp.data.model.Product;
import org.nelson.orderapp.data.repository.ProductRepository;
import org.nelson.orderapp.dto.request.CreateProductRequest;
import org.nelson.orderapp.dto.request.UpdateProductRequest;
import org.nelson.orderapp.dto.response.ProductResponse;
import org.nelson.orderapp.exception.OutOfStockException;
import org.nelson.orderapp.exception.ProductAlreadyExist;
import org.nelson.orderapp.exception.ProductNotFoundException;
import org.nelson.orderapp.mapper.ProductMapper;
import org.springframework.stereotype.Service;

import javax.naming.InsufficientResourcesException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class
ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponse createProduct(CreateProductRequest request) {
        if(productRepository.existsByProductName(request.getProductName())) {
            throw new ProductAlreadyExist("Product already exist");
        }
        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setAvailable(true);
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        product.setCreatedAt(LocalDateTime.now());

        Product saveProduct = productRepository.save(product);
        return productMapper.toResponse(saveProduct);
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findByIsAvailableTrue()
                .stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());

    }
    public ProductResponse getProductById(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(()-> new ProductNotFoundException("Product not found"));
        return productMapper.toResponse(product);
    }
    public ProductResponse updateProduct(String productId, UpdateProductRequest request) {
        Product product = productRepository.findById(productId)
                .orElseThrow(()-> new ProductNotFoundException("Product not found"));

        product.setProductName(request.getProductName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setAvailable(true);
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());

        return productMapper.toResponse(productRepository.save(product));
    }
    public void reduceProductQuantity(String productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        if (product.getQuantity() < quantity) {
            throw new OutOfStockException("insufficient stock");

        }
        product.setQuantity(product.getQuantity() - quantity);

        if (product.getQuantity() == 0) {
            product.setAvailable(false);
        }
        productRepository.save(product);
    }
    public void restoreProductQuantity(String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
        product.setQuantity(product.getQuantity() + quantity);
        product.setAvailable(true);
        productRepository.save(product);
    }
    public void deleteProductById(String productId) {
        productRepository.deleteById(productId);
    }

    public List<ProductResponse> getProductByCategory(String category) {
        return productRepository.findByCategory(category)
                .stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ProductResponse> searchProducts(String name){
        return productRepository.findByProductNameContainingIgnoreCase(name)
                .stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

}
