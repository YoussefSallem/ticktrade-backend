package com.ticktrade.ticktradebackend.product;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<?> getAllProducts() {

        List<ProductResponse> products = productService.findAllProducts();

        try {

            if (products.isEmpty()) {
                return ResponseEntity.noContent().build(); // 204
            }

            return ResponseEntity.ok(products); // 200

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getProductById(@PathVariable UUID id) {

        try {
            return productService.findProductById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @DeleteMapping("{product}")
    public ResponseEntity<?> removeProductById(@PathVariable Product product) {
        productService.deleteProductById(product.getId());
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@Valid @RequestBody NewProductRequest newProduct) {
        return ResponseEntity.ok(productService.saveProduct(newProduct));
    }

    @PutMapping("{id}")
    public ResponseEntity<?> updateProduct(@Valid @RequestBody UpdateProductRequest upr, @PathVariable UUID id) {
        try {
            ProductResponse updated = productService.updateProduct(upr, id);

            return ResponseEntity.ok(updated); // 200

        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage()); // 500
        }
    }

}
