package com.ecom.amazon.controller;

import com.ecom.amazon.payload.ProductDTO;
import com.ecom.amazon.payload.ProductResponse;
import com.ecom.amazon.service.ProductService;
import com.itextpdf.html2pdf.HtmlConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import com.itextpdf.html2pdf.ConverterProperties;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private TemplateEngine templateEngine;

    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts() {
        ProductResponse productResponse = productService.getAllProduct();
        return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }

    @GetMapping("/products")
    public String productsHtml(Model model) {
        ProductResponse allProducts = productService.getAllProduct();
        model.addAttribute("products", allProducts.getContent());

        return "products";
    }


    @GetMapping("/products/pdf")
    public ResponseEntity<byte[]> downloadProductsPdf() throws IOException {

        // 1. Fetch products
        ProductResponse response = productService.getAllProduct();

        // 2. Prepare Thymeleaf context
        Context context = new Context();
        context.setVariable("products", response.getContent());
        context.setVariable("pdfMode", true);

        // 3. Generate HTML from Thymeleaf template
        String html = templateEngine.process("products", context);

        // 4. Convert HTML into PDF
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        ConverterProperties properties = new ConverterProperties();

        String baseUri = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString() + "/";

        properties.setBaseUri(baseUri);

        HtmlConverter.convertToPdf(
                html,
                outputStream,
                properties
        );

        // 5. Return PDF as download
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=products.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(outputStream.toByteArray());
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
