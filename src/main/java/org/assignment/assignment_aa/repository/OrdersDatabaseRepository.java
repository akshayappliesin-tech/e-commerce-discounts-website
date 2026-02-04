package org.assignment.assignment_aa.repository;

import org.assignment.assignment_aa.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersDatabaseRepository extends JpaRepository<Order, Long> {
//    Order findByOrderId(Long orderId);
//    void deleteByOrderId(Long orderId);
//    Order findByOrderStatus(String orderStatus);
//    Order findByOrderCustomer(String orderCustomer);
//    Order findByOrderEmail(String orderEmail);
//    Order findByOrderPaymentId(String orderPaymentId);
//    Order findByOrderShippingId(String orderShippingId);
//    Order findByOrderTrackingNumber(String orderTrackingNumber);

//    Order findByOrderPaymentStatus(String orderPaymentStatus);
//    Order findByOrderNote(String orderNote);
//    Order findByOrderTime(String orderTime);
//    Order findByOrderTotal(Double orderTotal);
//    Order findByOrderProduct(String orderProduct);
//    Order findByOrderAddress(String orderAddress);
//    Order findByOrderPhone(String orderPhone);
//    Order findByOrderDate(String orderDate);
//    Order findByOrderStatusAndOrderPaymentStatus(String orderStatus, String orderPaymentStatus);
}
