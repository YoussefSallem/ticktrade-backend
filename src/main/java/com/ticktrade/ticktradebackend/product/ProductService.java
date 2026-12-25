package com.ticktrade.ticktradebackend.product;

import com.ticktrade.ticktradebackend.exception.ResourceNotFound;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> findAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(p -> new ProductResponse(
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getPrice(),
                        p.getImageUrl(),
                        p.getStockLevel(),
                        p.getCreatedAt(),
                        p.getUpdatedAt(),
                        p.getDeletedAt()
                ))
                .collect(Collectors.toList());
    }

    public Optional<ProductResponse> findProductById(UUID id) {

        return productRepository.findById(id)
                .map(product ->
                        new ProductResponse(
                                product.getId(),
                                product.getName(),
                                product.getDescription(),
                                product.getPrice(),
                                product.getImageUrl(),
                                product.getStockLevel(),
                                product.getCreatedAt(),
                                product.getUpdatedAt(),
                                product.getDeletedAt()
                        ));
    }

    //    Mock not best practice:
    public Product findProductById2(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound(
                        "Product with id " + id + " Not Found."
                ));
    }

    public void deleteProductById(UUID id) {

        boolean exists = productRepository.existsById(id);

        if (!exists) {
            throw new ResourceNotFound("Product with id " + id + " Not Found.");
        }
        productRepository.deleteById(id);
    }

    public UUID saveProduct(NewProductRequest newProdReq) {

        Product newProduct = new Product(newProdReq.name(),
                newProdReq.description(),
                newProdReq.price(),
                newProdReq.imageUrl(),
                newProdReq.stockLevel()
        );

        return productRepository.save(newProduct).getId();
    }

    /*
     1) Get the product, if it doesn't exist, then throw an exception.
     2) Check if the updated fields are null or the same (unchanged), then set the new values.
     3)
     */

    public ProductResponse updateProduct(UpdateProductRequest upProdReq, UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Product with id " + id + " Not Found."));

        if (upProdReq.name() != null && !upProdReq.name().equals(product.getName())) {
            product.setName(upProdReq.name());
        }

        if (upProdReq.description() != null && !upProdReq.description().equals(product.getDescription())) {
            product.setDescription(upProdReq.description());
        }

        if (upProdReq.price() != null && !upProdReq.price().equals(product.getPrice())) {
            product.setPrice(upProdReq.price());
        }

        if (upProdReq.stockLevel() != null && !upProdReq.stockLevel().equals(product.getStockLevel())) {
            product.setStockLevel(upProdReq.stockLevel());
        }

        if (upProdReq.isPublished() != null && !upProdReq.isPublished().equals(product.getPublished())) {
            product.setPublished(upProdReq.isPublished());
        }

        Product saved = productRepository.save(product);

        return mapToProductResponse(saved);
    }

    /* Method used to Map Product to the ProductResponse */

    private ProductResponse mapToProductResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getImageUrl(),
                product.getStockLevel(),
                product.getCreatedAt(),
                product.getUpdatedAt(),
                product.getDeletedAt()
        );
    }
}
