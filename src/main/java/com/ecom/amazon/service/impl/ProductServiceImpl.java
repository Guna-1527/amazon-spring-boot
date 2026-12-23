package com.ecom.amazon.service.impl;

import com.ecom.amazon.entity.Category;
import com.ecom.amazon.entity.Product;
import com.ecom.amazon.exception.ResourceNotFoundException;
import com.ecom.amazon.payload.ProductDTO;
import com.ecom.amazon.payload.ProductResponse;
import com.ecom.amazon.repository.CategoryRepository;
import com.ecom.amazon.repository.ProductRepository;
import com.ecom.amazon.service.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProductResponse getAllProduct() {
        List<Product> allProducts = productRepository.findAll();
        List<ProductDTO> dtoProducts = allProducts.stream().map(p -> modelMapper.map(p, ProductDTO.class)).toList();

        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(dtoProducts);
        return productResponse;
    }

    @Override
    public ProductDTO addProduct(Long productId, ProductDTO productDTO) {
        Category category = categoryRepository.findById(productId).orElseThrow(
                () -> new ResourceNotFoundException("CategoryId", "category", productId)
        );
        Product product = modelMapper.map(productDTO, Product.class);
        System.out.println("inside method");
        product.setImage("default.png");
        product.setCategory(category);
        product.setSpecialPrice(product.getPrice() - ((product.getDiscount() * 0.01) * product.getPrice()));
        productRepository.save(product);

        return modelMapper.map(product, ProductDTO.class);
    }

    @Override
    public ProductResponse searchByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(
                () -> new ResourceNotFoundException("Category", "category", categoryId)
        );

        List<Product> product = productRepository.findByCategory(category);
        List<ProductDTO> productDTOS = product.stream().map(pro -> modelMapper.map(pro, ProductDTO.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDTOS);

        return productResponse;
    }

    @Override
    public ProductResponse searchProductByKeyword(String keyword) {
        Optional<Product> product = productRepository.findByProductNameLikeIgnoreCase('%' + keyword + '%');

        List<ProductDTO> productDTOS = product.stream().map(pro -> modelMapper.map(product, ProductDTO.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDTOS);
        return productResponse;
    }

    @Override
    public ProductDTO updateProduct(Long productId, ProductDTO productDTO) {
        Product product = productRepository.findById(productId).orElseThrow(
                () -> new ResourceNotFoundException("Product", "product", productId)
        );

        product.setProductName(productDTO.getProductName());
        product.setPrice(productDTO.getPrice());
        product.setSpecialPrice(productDTO.getSpecialPrice());
        product.setImage(productDTO.getImage());
        product.setDescription(productDTO.getDescription());
        product.setDiscount(productDTO.getDiscount());
        product.setQuantity(productDTO.getQuantity());
        Product saved = productRepository.save(product);

        return modelMapper.map(product, ProductDTO.class);
    }

    @Override
    public ProductDTO deleteProduct(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow(
                () -> new ResourceNotFoundException("Product", "product", productId)
        );
        productRepository.delete(product);
        return modelMapper.map(product, ProductDTO.class);
    }

    @Override
    public ProductDTO uploadProductImage(Long productId, MultipartFile file) {
        return null;
    }
}
