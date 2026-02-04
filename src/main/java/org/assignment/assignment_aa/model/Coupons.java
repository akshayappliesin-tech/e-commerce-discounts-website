package org.assignment.assignment_aa.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "coupons")
public class Coupons {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long couponId;
    @JsonProperty("coupon_code")
    @Column(unique = true, name = "couponCode")
    private String couponCode;
    @JsonProperty("used_count")
    @Column(name = "usedCount")
    private String usedCount;
    @JsonProperty("coupon_type")
    @Column(name = "couponType")
    private String couponType;
    @JsonProperty("discount_percentage")
    @Column(name = "discountPercentage")
    private double discountPercentage;
    @JsonProperty("description")
    @Column(name = "description")
    private String description;
    @JsonProperty("status")
    @Column(name = "status")
    private String status;
    @JsonProperty("expiry_date")
    @Column(name = "expiryDate")
    private String expiryDate;
    @JsonProperty("created_date")
    @Column(name = "createdDate")
    private String createdDate;
    @JsonProperty("updated_date")
    @Column(name = "updatedDate")
    private String updatedDate;

}
