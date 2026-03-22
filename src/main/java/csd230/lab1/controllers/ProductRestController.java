package csd230.lab1.controllers;

import csd230.lab1.entities.ProductEntity;
import csd230.lab1.repositories.ProductEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Product REST API", description = "JSON API for managing products")
@RestController
@RequestMapping("/api/rest/products")
@CrossOrigin(origins = "*")
public class ProductRestController {

    private final ProductEntityRepository productRepository;

    public ProductRestController(ProductEntityRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Operation(summary = "Get all products as JSON")
    @ApiResponse(responseCode = "200", description = "Products retrieved successfully")
    @GetMapping
    public List<ProductEntity> all() {
        return productRepository.findAll();
    }

    @Operation(summary = "Get a single product by ID")
    @ApiResponse(responseCode = "200", description = "Product found and returned")
    @ApiResponse(responseCode = "404", description = "Product not found")
    @GetMapping("/{id}")
    public ProductEntity getProduct(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Operation(summary = "Create a new product")
    @ApiResponse(responseCode = "200", description = "Product created successfully")
    @PostMapping
    public ProductEntity newProduct(@RequestBody ProductEntity newProduct) {
        return productRepository.save(newProduct);
    }

    @Operation(summary = "Update a product")
    @ApiResponse(responseCode = "200", description = "Product updated successfully")
    @ApiResponse(responseCode = "404", description = "Product not found")
    @PutMapping("/{id}")
    public ProductEntity replaceProduct(@RequestBody ProductEntity newProduct, @PathVariable Long id) {
        return productRepository.findById(id)
                .map(product -> {
                    newProduct.setId(id);
                    return productRepository.save(newProduct);
                })
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Operation(summary = "Delete a product")
    @ApiResponse(responseCode = "200", description = "Product deleted successfully")
    @ApiResponse(responseCode = "404", description = "Product not found")
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        productRepository.delete(product);
    }
}