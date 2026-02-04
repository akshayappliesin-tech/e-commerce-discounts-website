package org.assignment.assignment_aa.repository;

import org.assignment.assignment_aa.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsRepository extends JpaRepository<Product, Long> {
//    Product findByProductId(Long product_id);
    @Query("SELECT p FROM Product p WHERE p.product_id = ?1 ")
    Product findByProductId(Long product_name);
}
