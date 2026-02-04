package org.assignment.assignment_aa.controller;

import org.assignment.assignment_aa.model.Product;
import org.assignment.assignment_aa.repository.ProductImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductImpl productImpl;

    @GetMapping("")
    public String product(){
        return "Welcome to Product Controller";
    }
    @GetMapping("/get-all-products")
    public ResponseEntity<List<Product>> listProducts() {
        List<Product> productList = productImpl.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(productList);
    }
}
