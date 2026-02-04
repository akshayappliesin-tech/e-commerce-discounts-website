package org.assignment.assignment_aa.repository;

import lombok.RequiredArgsConstructor;
import org.assignment.assignment_aa.model.Customer;
import org.assignment.assignment_aa.model.CustomerAddress;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CustomerImpl {
    private final CustomerRepository customerRepository;
    private final CustomerAddressRepository customerAddressRepository;

    public Customer getCustomerDetails(String customerEmail){
        Optional<Customer> customerDetails = customerRepository.findByCustomerEmail(customerEmail);
        if(customerDetails.isPresent()){
            return customerDetails.get();
        }else{
            // create a customer
            Customer customer = new Customer();
            customer.setCustomerEmail(customerEmail);
            Customer savedCustomer = saveCustomer(customer);
            return savedCustomer;
        }
    }

    public Customer saveCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public CustomerAddress saveCustomerAddress(CustomerAddress customerAddress){
        return customerAddressRepository.save(customerAddress);
    }
}
