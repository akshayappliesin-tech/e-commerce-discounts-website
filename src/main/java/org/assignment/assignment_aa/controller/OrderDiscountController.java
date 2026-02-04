package org.assignment.assignment_aa.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order/discount")
public class OrderDiscountController {

    @GetMapping("/apply")
    public String applyDiscount() {
        return "Discount applied!";
    }
}
