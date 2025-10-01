package com.example.productservice.service;

import java.util.List;

import com.example.productservice.dto.ProductRequestDTO;
import com.example.productservice.dto.ProductResponseDTO;

public interface ProductService {
	 ProductResponseDTO createProduct(ProductRequestDTO dto);
	    ProductResponseDTO getProductById(Long id);
	    List<ProductResponseDTO> getAllProducts();
	    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);
	    void deleteProduct(Long id);
}
