package org.assignment.assignment_aa.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.assignment.assignment_aa.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductImpl {

    private final ProductsRepository productsRepository;

    public List<Product> getAllProducts(){
        return productsRepository.findAll();
    }

    public Product saveProduct(Product product){
        return productsRepository.save(product);
    }

    public Product getProductById(Long productId){
        return productsRepository.findById(productId).orElse(null);
    }

    public Product getProductByName(Long productName){
        Product response =  productsRepository.findByProductId(productName);
        return response;
    }

    public boolean updateProductQuantity(Product product, int quantity){
        Product productResponse = productsRepository.findByProductId(product.getProduct_id());
        productResponse.setQuantity(productResponse.getQuantity() - quantity);
        Product updatedProduct = productsRepository.save(product);
        log.info("Product quantity updated successfully" + updatedProduct);
        return  updatedProduct.getQuantity() >= 0;
    }

}
