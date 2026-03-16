package com.finconsgroup.academy.fgbrewery.api;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.Customer;
import com.finconsgroup.academy.fgbrewery.exception.NotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/default")
public interface CustomerApi {

    @GetMapping("/{customerId}")
    ResponseEntity<Customer> getCustomerById(@PathVariable @Max(1000) @Min(0) Integer customerId) throws NotFoundException;

    @GetMapping()
    ResponseEntity<List<Customer>> getAllCustomers() throws NotFoundException;

    @GetMapping("/{customerId}/beers")
    ResponseEntity<List<Beer>> getCustomerBeers(Integer customerId) throws NotFoundException;

    @DeleteMapping("/{customerId}")
    ResponseEntity<String> deleteCustomerById(@PathVariable @Max(1000) @Min(0) Integer customerId);

    @PostMapping
    ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer);

    @PatchMapping
    ResponseEntity<Customer> updateCustomer(@RequestParam @Max(1000) @Min(0) Integer customerId, @RequestParam @Size(max = 30) String name);

    @RequestMapping(method=RequestMethod.GET, path = "/search")
    ResponseEntity<List<Customer>> getCustomerByCityName(@RequestParam @Size(max=100) String city) throws NotFoundException;

    @PutMapping ("/simulaterollback")
    ResponseEntity<Customer> createCustomerWithRollback(@Valid @RequestBody Customer customer);

    @PutMapping ("/opt")
    ResponseEntity<Customer> simulateOptimisticLock();



}
