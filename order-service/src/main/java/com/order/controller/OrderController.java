package com.order.controller;

import com.order.entity.Orders;
import com.order.model.CustomerResponse;
import com.order.service.CustomerService;
import com.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/orders")
public class OrderController {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private OrderService orderService;

    public OrderController(CustomerService customerService, OrderService orderService) {
        this.customerService = customerService;
        this.orderService = orderService;
    }

    @GetMapping({"", "/"})
    public ResponseEntity<List<Orders>> getOrders() {
        return ResponseEntity.ok().body(orderService.getAllOrders());
    }

    @PostMapping({"", "/"})
    public ResponseEntity<String> createOrder(@RequestBody Orders orders) {
        CustomerResponse response = customerService.getCustomer(orders.getCustomerId());
        if ((response.getErrorMsg() != null) && (response.getErrorMsg().contains("Customer Not Found."))) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response.getErrorMsg());
        } else if ((response.getErrorMsg() != null) && (response.getErrorMsg().contains("Customer Service is Unavailable"))) {

            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("Customer Service is Unavailable, Please try again later!.");
        }


        return ResponseEntity.ok().body("Order placed For Customer" + orderService.createOrder(orders));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable Long id) {
        return ResponseEntity.ok().body(customerService.getCustomer(id));
    }
}
