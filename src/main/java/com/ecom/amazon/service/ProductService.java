package com.ecom.amazon.service;

import com.ecom.amazon.entity.Product;
import com.ecom.amazon.payload.ProductDTO;
import com.ecom.amazon.payload.ProductResponse;
import org.springframework.web.multipart.MultipartFile;

public interface ProductService {

    ProductResponse getAllProduct();

    ProductDTO addProduct(Long id, ProductDTO productDTO);

    ProductResponse searchByCategory(Long categoryId);

    ProductResponse searchProductByKeyword(String keyword);

    ProductDTO updateProduct(Long productId, ProductDTO productDTO);

    ProductDTO deleteProduct(Long productId);

    ProductDTO uploadProductImage(Long productId, MultipartFile file);
}
