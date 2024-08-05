package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.ProductDto;
import com.phoenix.Souq.entity.Product;
import com.phoenix.Souq.exception.ProductNotFoundException;
import com.phoenix.Souq.mapper.ProductMapper;
import com.phoenix.Souq.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productMapper = productMapper;
        this.productRepository = productRepository;
    }

    public ProductDto convertToDto(Product product) {
        return productMapper.toDto(product);
    }

    public Product convertToEntity(ProductDto productDto) {
        return productMapper.toEntity(productDto);
    }

    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public ProductDto getProductById(Long id) {
        return convertToDto(productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id)));
    }

    public ProductDto getProductByName(String name) {
        return convertToDto(productRepository.findByName(name).orElseThrow(() -> new ProductNotFoundException("Product not found with name: " + name)));
    }

    public List<ProductDto> getProductsByCategory(String category) {
        return productRepository.findByCategory(category).stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public ProductDto createProduct(ProductDto productDto) {
        Product product = convertToEntity(productDto);
        return convertToDto(productRepository.save(product));
    }

    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product product = convertToEntity(productDto);
        product.setId(id);
        return convertToDto(productRepository.save(product));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}