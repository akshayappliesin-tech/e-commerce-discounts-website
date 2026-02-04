package org.assignment.assignment_aa.controller;

import lombok.RequiredArgsConstructor;
import org.assignment.assignment_aa.model.Customer;
import org.assignment.assignment_aa.repository.CustomerImpl;
import org.assignment.assignment_aa.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerImpl customerImpl;

    @RequestMapping("/login/{email}")
    public ResponseEntity<Customer> customerLogin(@PathVariable("email") String customerEmail){
        Customer customer = customerImpl.getCustomerDetails(customerEmail);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customer);
    }
}
