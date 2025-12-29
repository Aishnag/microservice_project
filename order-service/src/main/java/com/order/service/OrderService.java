package com.order.service;

import com.order.entity.Orders;
import org.springframework.stereotype.Service;

import java.util.List;


public interface OrderService {

    List<Orders> getAllOrders();

    Orders createOrder(Orders order);

}
