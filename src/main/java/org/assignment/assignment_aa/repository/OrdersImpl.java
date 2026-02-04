package org.assignment.assignment_aa.repository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.assignment.assignment_aa.model.Customer;
import org.assignment.assignment_aa.model.CustomerAddress;
import org.assignment.assignment_aa.model.Order;
import org.assignment.assignment_aa.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrdersImpl {

    private final OrdersDatabaseRepository ordersDatabaseRepository;
    private final ProductImpl productImpl;
    private final CustomerImpl customerImpl;

    @Transactional
    public String createOrder(Order order) {
        //validate the order
        log.info("Create Order details: {}", order);
        if(order.getCustomer() != null && !order.getListOfProducts().isEmpty()){
            //validate the products
            log.info("Create Order products");

            double orderTotal = 0.0;
            List<Product> managedProducts = new ArrayList<>();
            for(Product product : order.getListOfProducts()){
                if(product.getQuantity() <= 0){
                    log.info("Order not created due to invalid product quantity");
                    return "Product quantity cannot be less than or equal to zero!";
                }
                Product productResponse = productImpl.getProductByName(product.getProduct_id());
                log.info("Product response: {}", productResponse);
                if(productResponse == null){
                    log.info("Product not available!");
                    return "Product not available!";
                }else if(productResponse.getQuantity() < product.getQuantity()){
                    log.info("Product quantity is not available!");
                    return "Product quantity is not available!";
                }
                log.info("Product quantity available!" + productResponse.getProductName());
                if(productImpl.updateProductQuantity(productResponse, product.getQuantity())){
                    orderTotal += product.getQuantity() * productResponse.getPrice();
                } else{
                    log.info("Order not created due to insufficient product quantity");
                    return "Insufficient product quantity!";
                }
                managedProducts.add(productResponse);
            }
            log.info("Order total: {}", orderTotal);
            order.setListOfProducts(managedProducts);
            order.setOrder_total(orderTotal);
            order.setOrder_status("Pending");
            LocalDate today = LocalDate.now();
            order.setOrder_date(today);
            order.setOrder_time(today.atTime(LocalTime.now()));

            // update customer address
            log.info("Saving customer address!");
            CustomerAddress customerAddress = order.getCustomer().getAddresses().get(0);
            customerAddress.setCustomer(order.getCustomer());
            customerImpl.saveCustomerAddress(customerAddress);
            log.info("Customer address saved successfully!");

            // Update Customer
            log.info("Updating Customer !");
            Customer customer = order.getCustomer();
            customer.setOrdersList(order.getCustomer().getOrdersList());
            customer.getAddresses().add(customerAddress);
            //Save Customer
            customerImpl.saveCustomer(customer);
            log.info("Updating Customer Address Successful!");

            log.info("Saving New Order!");
            saveOrder(order);
            log.info("Order created successfully!");
            return order.getOrder_tracking_number();
        }
        return null;
    }
    public List<Order> getAllOrders() {
       List<Order> orderList = ordersDatabaseRepository.findAll();
        return orderList;
    }

    public Order getOrderById(Long orderId) {
        return ordersDatabaseRepository.findById(orderId).orElse(null);
    }

    public void deleteOrderById(Long orderId) {
        ordersDatabaseRepository.deleteById(orderId);
    }

    public Order saveOrder(Order order) {
        log.info("Saving order: {}", order);
        Order savedOrder =  ordersDatabaseRepository.save(order);
        log.info("Order saved successfully: {}", savedOrder);
        return savedOrder;
    }

}
