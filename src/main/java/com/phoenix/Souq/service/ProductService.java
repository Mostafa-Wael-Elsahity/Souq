package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.ProductDto;
import com.phoenix.Souq.entity.Product;
import com.phoenix.Souq.mapper.ProductMapper;
import com.phoenix.Souq.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDto> getAllProducts() {
        return ProductMapper.INSTANCE.toDtoList(productRepository.findAll());
    }

    public ProductDto getProductById(Long id) {
        return ProductMapper.INSTANCE.toDto(productRepository.findById(id).get());
    }

    public ProductDto createProduct(ProductDto productDto) {
        Product product = ProductMapper.INSTANCE.toEntity(productDto);
        product = productRepository.save(product);
        return ProductMapper.INSTANCE.toDto(product);
    }

    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product product = ProductMapper.INSTANCE.toEntity(productDto);
        product.setId(id);
        product = productRepository.save(product);
        return ProductMapper.INSTANCE.toDto(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}