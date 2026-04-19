package com.ProdCRUD_Handson.Controller;

import com.ProdCRUD_Handson.Model.Product;
import com.ProdCRUD_Handson.Service.ProdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1") // Good practice: version your APIs
public class ProdController {

    @Autowired
    private ProdService prodServ;

    // Create: Add product details
    @PostMapping("/product/add")
    public ResponseEntity<Object> postProd(@RequestBody Product product) {
        return prodServ.postProduct(product);
    }

    // Read: Get all Product details
    @GetMapping("/product/get")
    public ResponseEntity<Object> getProd() {
        return prodServ.getProduct();
    }

    // Update: ID as PathVariable, product details in RequestBody
    @PutMapping("/product/{id}")
    public ResponseEntity<Object> updProd(@PathVariable int id, @RequestBody Product product) {
        return prodServ.updProd(id, product);
    }

    // Delete: ID as PathVariable
    @DeleteMapping("/product/{id}")
    public ResponseEntity<Object> deleteProdById(@PathVariable int id) {
        return prodServ.deleteProdById(id);
    }

    // Search: Get product items by vendor using RequestParam
    // Example URL: /api/v1/product/vendor?value=Apple
    @GetMapping("/product/vendor")
    public ResponseEntity<Object> getByVendor(@RequestParam String value) {
        return prodServ.getByVendor(value);
    }
}