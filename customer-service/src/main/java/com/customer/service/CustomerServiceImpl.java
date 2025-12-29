package com.customer.service;

import com.customer.entity.Customer;
import com.customer.exception.CustomerAlreadyExistsException;
import com.customer.exception.CustomerNotFoundException;
import com.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    CustomerRepository customerRepository;

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Optional<Customer> getCustomerById(Long id) {
        Optional<Customer> customerOptional = customerRepository.findById(id);
        if (customerOptional.isEmpty()) {
            throw new CustomerNotFoundException(id);
        }
        return customerOptional;
    }

    @Override
    public Customer getCustomerByEmail(String email) {
        return customerRepository.getCustomerByEmail(email);

    }

    @Override
    public Customer createCustomer(Customer newCustomer) {

        Customer customer = customerRepository.getCustomerByEmail(newCustomer.getEmail());

        if (customer != null) {
            throw new CustomerAlreadyExistsException(newCustomer.getEmail());
        }
        return customerRepository.save(newCustomer);
    }

    @Override
    public Customer updateCustomer(Customer customer, Long id) {
        Optional<Customer> customerOptional = customerRepository.findById(id);
        if (customerOptional.isPresent()) {
            Customer updatedCustomer = customerOptional.get();
            updatedCustomer.setName(customer.getName());
            updatedCustomer.setEmail(customer.getEmail());
            updatedCustomer.setLocation(customer.getLocation());

        }
        return customerRepository.save(customer);
    }

    @Override
    public String deleteCustomer(Long id) {

        Optional<Customer> customerOptional = customerRepository.findById(id);

        if (customerOptional.isEmpty()) {
            return "Customer with id " + id + " not found";
        }

        customerRepository.deleteById(id);

        return "Customer with id " + id + " has been deleted";
    }

}

