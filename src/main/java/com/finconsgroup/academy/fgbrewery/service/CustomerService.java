package com.finconsgroup.academy.fgbrewery.service;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.Customer;

import java.util.List;

public interface CustomerService {

    Customer getCustomerById(int customerId);

    List<Customer> getAllCustomers();

    Customer saveNewCustomer(Customer customerDto);

    Customer updateCustomer(Integer customerId, String customerName);

    void deleteCustomerById(int customerId);

    List<Beer> getCustomerBeers(Integer customerId);

    List<Customer> findByCityName(String cityName);

    Customer updateCustomerWithRollback(Customer customer);

    void simulateOptimisticLock(Integer id, String name);

}
