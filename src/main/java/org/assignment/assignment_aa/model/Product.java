package org.assignment.assignment_aa.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.web.bind.annotation.GetMapping;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("product_id")
    private Long product_id;
    @JsonProperty("productName")
    private String productName;
    @JsonProperty("product_price")
    private double price;
    @JsonProperty("product_quantity")
    private int quantity;
    @JsonProperty("product_image")
    private String product_image;
    @JsonProperty("product_description")
    private String product_description;
    @JsonProperty("product_category")
    private String productCategory;
    @JsonProperty("product_status")
    private String productStatus;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = true)
    private Order orders;

//    private String product_date;
//    private String product_time;
//    private String product_address;
//    private String product_city;
//    private String product_country;
//    private String product_zipcode;
//    private String product_phone;
//    private String product_email;
//    private String product_tracking_number;
//    private String product_payment_method;

}
