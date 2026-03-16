package com.finconsgroup.academy.fgbrewery.repository;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.Customer;

import java.util.List;

public interface CustomerRepository {

    Customer findById(int id);

    List<Customer> findAll();

    void deleteById(int id);

    Customer save(Customer customer);

    List<Beer> getCustomerBeers(Integer customerId);

    List<Customer> findByCityName(String cityName);

    Customer updateCustomerWithRollback(Customer customer);

    Customer updateCustomerNameById(Integer id, String name);

}
