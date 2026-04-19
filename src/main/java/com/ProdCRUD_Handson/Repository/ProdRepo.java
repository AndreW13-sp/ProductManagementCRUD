package com.ProdCRUD_Handson.Repository;

import com.ProdCRUD_Handson.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProdRepo extends JpaRepository<Product, Integer> {
    
    // Custom query methods derived from names
    boolean existsBySku(int sku);
    
    List<Product> findByVendor(String vendor);
}