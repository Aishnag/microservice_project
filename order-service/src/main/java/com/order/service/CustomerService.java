package com.order.service;

import com.order.client.CustomerClient;
import com.order.exception.CustomerNotFoundException;
import com.order.model.Customer;
import com.order.model.CustomerResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    @Autowired
    private CustomerClient client;

    @CircuitBreaker(name = "customerServiceCB", fallbackMethod = "fallbackGetCustomer")
    public CustomerResponse getCustomer(Long id) {
        CustomerResponse response = new CustomerResponse();
        Customer customer = client.findCustomerById(id);
        if (customer != null) {
            response.setCustomer(customer);
            response.setIsError(false);
        }
        return response;

    }

    public CustomerResponse fallbackGetCustomer(Long id, Throwable throwable) {
        CustomerResponse response = new CustomerResponse();
        if (throwable instanceof CustomerNotFoundException ex) {
            throw ex;

        } else {
            response.setIsError(true);
            response.setErrorMsg("Customer Service is Unavailable, Please try again later!.");
        }

        return response;

    }
}
