package org.assignment.assignment_aa.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.assignment.assignment_aa.model.Customer;
import org.assignment.assignment_aa.model.Product;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

//@Entity
//@Getter
//@Setter
public class OrderDTO {

//    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
//    @Column(name = "order_id", columnDefinition = "UUID")
//    private UUID order_id;
//
//    @JsonProperty("order_status")
//    private String order_status;
//    @JsonProperty("order_date")
//    private LocalDate order_date;
//    @JsonProperty("order_time")
//    private LocalDateTime order_time;
//    @JsonProperty("order_note")
//    private String order_note;
//    @JsonProperty("order_payment_method")
//    private String order_payment_method;
//    @JsonProperty("order_tracking_number")
//    private String order_tracking_number;
//    @JsonProperty("order_total")
//    private Double order_total;
//
//    @OneToMany(mappedBy = "orders", cascade = CascadeType.ALL, orphanRemoval = true)
//    @JsonProperty("listOfProducts")
//    @NonNull
//    private List<Product> listOfProducts = new ArrayList<>();
//
//    // @ManyToOne defines the relationship to the Customer.
//    // @JoinColumn specifies the actual foreign key column name in the 'orders' table.
//    @ManyToOne
//    @JoinColumn(name = "customer_email", nullable = false)
//    @JsonProperty("customer")
//    @NonNull
//    private Customer customer;
}
