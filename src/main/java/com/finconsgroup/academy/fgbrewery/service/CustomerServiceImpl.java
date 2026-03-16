package com.finconsgroup.academy.fgbrewery.service;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.Customer;
import com.finconsgroup.academy.fgbrewery.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@EnableAsync
public class CustomerServiceImpl implements CustomerService {

    public final CustomerRepository customerRepository;

    public CustomerServiceImpl(@Qualifier("customerDbFacade") CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer getCustomerById(int customerId) {
        return customerRepository.findById(customerId);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer saveNewCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Integer customerId, String customerName) {
        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            return null;
        }
        customer.setName(customerName);
        return customerRepository.save(customer);
    }

    @Override
    public void deleteCustomerById(int customerId) {
        customerRepository.deleteById(customerId);
    }

    @Override
    public List<Beer> getCustomerBeers(Integer customerId) {
        return customerRepository.getCustomerBeers(customerId);
    }

    @Override
    public List<Customer> findByCityName(String cityName) {
        return customerRepository.findByCityName(cityName);
    }

    @Override
    public Customer updateCustomerWithRollback(Customer customer) {
        return customerRepository.updateCustomerWithRollback(customer);
    }

    // this method is for testing the execution of two threads in the same process
    // we call two update operations executed almost at the same time
    @Override
    @Async
    public void simulateOptimisticLock(Integer id, String name) {
        customerRepository.updateCustomerNameById(id, name);
    }
}
