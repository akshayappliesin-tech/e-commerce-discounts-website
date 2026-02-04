package org.assignment.assignment_aa.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.assignment.assignment_aa.model.Order;
import org.assignment.assignment_aa.repository.OrdersImpl;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrdersImpl ordersImpl;

    @PostMapping("/create-order")
    public String createOrder(@RequestBody Order orderDetails) {
        log.info("Order Details: {}", orderDetails);
        ordersImpl.createOrder(orderDetails);
        return "Order created!";
    }

    @GetMapping("/get-all-orders")
    public String getAllOrders() {
        return "All orders";
    }
}
