package com.klinhbeauty.backend.service;

import com.klinhbeauty.backend.entity.Product;
import com.klinhbeauty.backend.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Product getProductById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Không tìm thấy sản phẩm có ID: " + id
            ));
    }

    public Product createProduct(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Product product = getProductById(id);

        product.setName(updatedProduct.getName());
        product.setBrand(updatedProduct.getBrand());
        product.setCat(updatedProduct.getCat());
        product.setPrice(updatedProduct.getPrice());
        product.setVolume(updatedProduct.getVolume());
        product.setImage(updatedProduct.getImage());
        product.setDescription(updatedProduct.getDescription());
        product.setBenefits(updatedProduct.getBenefits());
        product.setSkinType(updatedProduct.getSkinType());
        product.setUsage(updatedProduct.getUsage());
        product.setNote(updatedProduct.getNote());

        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }
}