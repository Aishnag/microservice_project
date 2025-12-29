package com.customer.exception;


import lombok.Getter;

@Getter
public class CustomerNotFoundException extends RuntimeException {

    private final Long customerId;

    public CustomerNotFoundException(Long id) {
        super("Customer with id " + id + " not found");
        this.customerId = id;
    }

    public CustomerNotFoundException(String msg, Long id) {
        super(msg);
        this.customerId = id;
    }

    public CustomerNotFoundException(String msg) {
        super(msg);
        this.customerId = null;
    }


}

