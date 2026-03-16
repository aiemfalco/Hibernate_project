package com.finconsgroup.academy.fgbrewery.repository.db;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.domain.Customer;
import com.finconsgroup.academy.fgbrewery.domain.db.BeerDto;
import com.finconsgroup.academy.fgbrewery.domain.db.CustomerAddressDto;
import com.finconsgroup.academy.fgbrewery.domain.db.CustomerDto;
import com.finconsgroup.academy.fgbrewery.repository.BeerRepository;
import com.finconsgroup.academy.fgbrewery.repository.CustomerRepository;
import com.finconsgroup.academy.fgbrewery.repository.db.mapper.BeerMapper;
import com.finconsgroup.academy.fgbrewery.repository.db.mapper.CustomerMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// new layer between frontend(API) and repository(DB) that works with JPA, so here we map customerDto in customer to send to the api
@Component
@Slf4j
public class CustomerDbFacade implements CustomerRepository {

    @PersistenceContext
    EntityManager entityManager;

    private final CustomerDbRepository customerDbRepository;
    private final CustomerAddressDbRepository customerAddressDbRepository;

    public CustomerDbFacade(CustomerDbRepository customerDbRepository, CustomerAddressDbRepository customerAddressDbRepository) {
        this.customerDbRepository = customerDbRepository;
        this.customerAddressDbRepository = customerAddressDbRepository;
    }

    @Override
    public void deleteById(int id) {
        customerDbRepository.deleteById(id);
    }

    @Override
    public List<Customer> findAll() {
        return CustomerMapper.INSTANCE.toCustomerList(customerDbRepository.findAll());
    }

    @Override
    public Customer findById(int id) {
        Optional<CustomerDto> customerDtoOptional = customerDbRepository.findById(id);
        return customerDtoOptional.map(CustomerMapper.INSTANCE::toCustomer).orElse(null);
    }

    @Override
    public List<Beer> getCustomerBeers(Integer customerId) {
        return List.of();
    }

    // save operation is long because we have to save and map the customer and then the customerAddress related
    @Override
    @Transactional
    public Customer save(Customer customer) {

        CustomerDto customerDto = CustomerMapper.INSTANCE.toCustomerDto(customer);
        List<CustomerAddressDto> customerAddressDtoListInput = customerDto.getCustomerAddressDtos();

        Optional<CustomerDto> customerDtoOptional = Optional.empty();
        if (customer.getId() != null) {
            // this is the customer from db
            customerDtoOptional = customerDbRepository.findById(customer.getId());
        }

        CustomerDto customerFromDb = null; // why null?
        if (customerDtoOptional.isPresent()) {
            customerFromDb = customerDtoOptional.get();
            customerFromDb.setName(customer.getName());
            customerFromDb = customerDbRepository.save(customerFromDb);
        } else {
            // if there's no customer in the db then set the id to null and address to null and save
            //1 step - save the customerDTO only
            customerDto.setId(null);
            customerDto.setCustomerAddressDtos(null);
            customerFromDb = customerDbRepository.save(customerDto);
        }

        if (customerAddressDtoListInput != null && !customerAddressDtoListInput.isEmpty()) {
            for (CustomerAddressDto addressDto : customerAddressDtoListInput) {

                Optional<CustomerAddressDto> addressDtoOptional;
                if (addressDto.getId() != null) {
                    // this is the address of the customer from db
                    addressDtoOptional = customerAddressDbRepository.findById(addressDto.getId());
                    if (addressDtoOptional.isPresent()) {
                        // if present then update
                        CustomerAddressDto customerAddressDtoFromDb = addressDtoOptional.get();
                        customerAddressDtoFromDb.setCity(addressDto.getCity());
                        customerAddressDtoFromDb.setStreet(addressDto.getStreet());
                        customerAddressDtoFromDb.setNation(addressDto.getNation());
                        customerAddressDtoFromDb.setZipCode(addressDto.getZipCode());
                        // and then save
                        customerAddressDbRepository.save(customerAddressDtoFromDb);
                    } else {
                        // if address is not in the db then create it, set id null, set the customer related and save
                        addressDto.setId(null);
                        addressDto.setCustomerDto(customerFromDb);
                        customerAddressDbRepository.save(addressDto);
                    }
                } else {
                    // if address is null(so it is not present in the db) then create and save to db
                    addressDto.setCustomerDto(customerFromDb);
                    customerAddressDbRepository.save(addressDto);
                }
            }
        }

        // fast method
//        if (customerDto.getCustomerAddressDtos() != null) {
//            customerDto.getCustomerAddressDtos()
//                    .forEach(address -> address.setCustomerDto(customerDto));
//        }

        // reload customer from db
        entityManager.refresh(customerFromDb);

        return CustomerMapper.INSTANCE.toCustomer(customerFromDb);
    }

    @Override
    public List<Customer> findByCityName(String cityName) {
        return CustomerMapper.INSTANCE.toCustomerList(customerDbRepository.findByCityName(cityName));
    }

    // this annotation is helpful to say "if the same two operations are called simultaneously, hook up the second to the first one"
    @Transactional(value = Transactional.TxType.REQUIRED)
    public Customer updateCustomerWithRollback(Customer customer) {

        CustomerDto customerDto = CustomerMapper.INSTANCE.toCustomerDto(customer);

        // this is the customer from db
        Optional<CustomerDto> customerDtoOptional = customerDbRepository.findById(customer.getId());
        if (customerDtoOptional.isEmpty()) {
            log.info("Customer not found");
            throw new RuntimeException("Customer not found");
        }

        // variable swap simply
        CustomerDto customerFromDb = customerDtoOptional.get();
        customerFromDb.setName("Prova modifica");
        customerDbRepository.save(customerDtoOptional.get());

        int i = 1/0;
        return null;
    }

    @Override
    @Transactional(value = Transactional.TxType.REQUIRES_NEW)
    public Customer updateCustomerNameById(Integer id, String name) {
        try {
            Optional<CustomerDto> customerDtoOptional = customerDbRepository.findById(id);
            if (customerDtoOptional.isPresent()) {
                CustomerDto customerDtoFromDb = customerDtoOptional.get();
                customerDtoFromDb.setName(name);
                log.info("Updating customer with id {}, name {} and version {}", customerDtoFromDb.getId(), customerDtoFromDb.getName(), customerDtoFromDb.getVersion());
                customerDbRepository.saveAndFlush(customerDtoFromDb);
                log.info("Updated customer with id {}, name {} and version {}", customerDtoFromDb.getId(), customerDtoFromDb.getName(), customerDtoFromDb.getVersion());
            }

        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);
        }
        return null;
    }

}
