package com.ProdCRUD_Handson.Service;

import com.ProdCRUD_Handson.Model.Product;
import com.ProdCRUD_Handson.Repository.ProdRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdService {
    @Autowired
    private ProdRepo prodRepo;

    public ResponseEntity<Object> postProduct(Product product) {
        if (prodRepo.existsBySku(product.getSku())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("SKU already exists");
        }
        try {
            Product savedProduct = prodRepo.save(product);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    public ResponseEntity<Object> getProduct() {
        List<Product> products = prodRepo.findAll();
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(products);
    }

    public ResponseEntity<Object> getByVendor(String value) {
        List<Product> vendorProducts = prodRepo.findByVendor(value);
        if (vendorProducts.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(vendorProducts);
    }

    public ResponseEntity<Object> updProd(int id, Product product) {
        Optional<Product> optionalProd = prodRepo.findById(id);
        if (optionalProd.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Product existProd = optionalProd.get();
            existProd.setPrice(product.getPrice());
            existProd.setStock(product.getStock());
            return ResponseEntity.ok(prodRepo.save(existProd));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    public ResponseEntity<Object> deleteProdById(int id) {
        if (!prodRepo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            prodRepo.deleteById(id);
            return ResponseEntity.ok("Deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}