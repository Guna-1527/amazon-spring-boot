package com.ecom.amazon.controller;

import com.ecom.amazon.payload.ProductDTO;
import com.ecom.amazon.payload.ProductResponse;
import com.ecom.amazon.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts() {
        ProductResponse productResponse = productService.getAllProduct();
        return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }

    @PostMapping("/admin/{id}/add-product")
    public ResponseEntity<ProductDTO> createProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        ProductDTO newProduct = productService.addProduct(id, productDTO);
        return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/delete-product/{id}")
    public ResponseEntity<ProductDTO> deleteProduct(@PathVariable Long id) {
        ProductDTO productDTO = productService.deleteProduct(id);
        return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }

    @PutMapping("/admin/update/{id}")
    public ResponseEntity<ProductDTO> updateProducts(@PathVariable("id") Long productId, @RequestBody ProductDTO productDTO) {
        ProductDTO productDTO1 = productService.updateProduct(productId, productDTO);
        return new ResponseEntity<>(productDTO1, HttpStatus.OK);
    }

    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponse> getProductsByCategory(@PathVariable Long categoryId) {
        ProductResponse productResponse = productService.searchByCategory(categoryId);
        return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }

    @GetMapping("/public/products/keyword/{keyword}")
    public ResponseEntity<ProductResponse> getProductsByKeyword(@PathVariable String keyword){
        ProductResponse productResponse = productService.searchProductByKeyword(keyword);
        return new ResponseEntity<>(productResponse, HttpStatus.FOUND);
    }
}
