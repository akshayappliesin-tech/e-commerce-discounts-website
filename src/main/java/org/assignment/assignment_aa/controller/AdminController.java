package org.assignment.assignment_aa.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/generate-discount-coupon")
    public String generateDiscountCoupon() {
        return "Discount Coupon Generated!";
    }

    @RequestMapping("/dashboard")
    public String dashboard() {
        return "Admin Dashboard";
    }

    @RequestMapping("/purchases")
    public String orders() {
        return "purchases";
    }

    @RequestMapping("/get-revenue")
    public String generateRevenue() {
        return "generateRevenue";
    }

    @RequestMapping("/get-total-discounts")
    public String generateTotalDiscount() {
        return "generateTotalDiscounts";
    }

    @RequestMapping("/products")
    public String products() {
        return "Products";
    }

    @RequestMapping("/users")
    public String users() {
        return "Users";
    }

    @RequestMapping("/settings")
    public String settings() {
        return "Settings";
    }

    @RequestMapping("/logout")
    public String logout() {
        return "Logout";
    }

}
