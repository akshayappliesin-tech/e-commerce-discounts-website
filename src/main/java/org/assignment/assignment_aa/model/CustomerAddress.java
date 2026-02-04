package org.assignment.assignment_aa.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeId;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Entity
@Table(name = "customer_address")
public class CustomerAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customer_address_id;
    @JsonProperty("address_line_1")
    private String address_line_1;
    @JsonProperty("address_line_2")
    private String address_line_2;
    @JsonProperty("city")
    private String city;
    @JsonProperty("country")
    private String country;
    @JsonProperty("zipcode")
    private String zipcode;
    @JsonProperty("phone")
    private String phone;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
}
