package com.finconsgroup.academy.fgbrewery.controller;

import com.finconsgroup.academy.fgbrewery.api.CustomerApi;
import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.Customer;
import com.finconsgroup.academy.fgbrewery.exception.NotFoundException;
import com.finconsgroup.academy.fgbrewery.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Slf4j
@RestController
@RequestMapping(value = "api/v1/customers")
@Validated
public class CustomerController implements CustomerApi {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Override
    public ResponseEntity<Customer> getCustomerById(Integer customerId) throws NotFoundException {
        log.info("Enter getCustomerById with id {}", customerId);
        Customer customer = customerService.getCustomerById(customerId);

        if (customer == null) {
            throw new NotFoundException(String.format("Nessun customer con id %s trovato!", customerId));
        }

        Link allCustomer = linkTo(methodOn(CustomerController.class)
                .getAllCustomers()).withRel("allCustomer");
        customer.add(allCustomer);

        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<Customer>> getAllCustomers() throws NotFoundException {
        List<Customer> allCustomers = customerService.getAllCustomers();
        if (allCustomers.isEmpty())
            throw new NotFoundException("Nessun customer trovato!");

        for (Customer customer : allCustomers) {
            Integer customerId = customer.getId();
            Link selfLink = linkTo(CustomerController.class).slash(customerId).withSelfRel();
            customer.add(selfLink);
            if (!customerService.getCustomerBeers(customerId).isEmpty()) {
                Link beersLink = linkTo(CustomerController.class).slash(customerId).slash("beers").withRel("customerBeers");
                customer.add(beersLink);
            }
        }

        return new ResponseEntity<>(allCustomers, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<Beer>> getCustomerBeers(Integer customerId) throws NotFoundException {
        List<Beer> customerBeers = customerService.getCustomerBeers(customerId);

        if (CollectionUtils.isEmpty(customerBeers)) {
            throw new NotFoundException("Nessun birra trovata!");
        }
        return new ResponseEntity<>(customerBeers, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<String> deleteCustomerById(Integer customerId) {
        customerService.deleteCustomerById(customerId);
        return new ResponseEntity<>("Customer" + customerId + " deleted", HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Customer> createCustomer(Customer customer) {
        Customer newCustomer = customerService.saveNewCustomer(customer);
        return new ResponseEntity<>(newCustomer, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<Customer> updateCustomer(Integer customerId, String name) {
        Customer updatedCustomer = customerService.updateCustomer(customerId, name);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<Customer>> getCustomerByCityName(String city) throws NotFoundException {
        List<Customer> result = customerService.findByCityName(city);
        if (CollectionUtils.isEmpty(result)) {
            throw new NotFoundException("No customers found!");
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Customer> createCustomerWithRollback(Customer customer) {
        return new ResponseEntity<>(customerService.updateCustomerWithRollback(customer), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Customer> simulateOptimisticLock() {

        customerService.simulateOptimisticLock(1, "Libero");
        customerService.simulateOptimisticLock(1, "Mario");

        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
