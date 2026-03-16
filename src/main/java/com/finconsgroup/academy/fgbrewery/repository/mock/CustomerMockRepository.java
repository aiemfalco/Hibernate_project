package com.finconsgroup.academy.fgbrewery.repository.mock;

import com.finconsgroup.academy.fgbrewery.bootstrap.BeerLoader;
import com.finconsgroup.academy.fgbrewery.bootstrap.BeerUPC;
import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.domain.Customer;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

@Component
public class CustomerMockRepository implements com.finconsgroup.academy.fgbrewery.repository.CustomerRepository {

    private final List<Customer> customers;

    public CustomerMockRepository(BeerLoader bearLoader) {
        this.customers = bearLoader.getCustomerList();
    }

    @Override
    public Customer findById(int id) {
        Predicate<Customer> idPredicate = (x) -> x.getId() == id;
        return customers.stream().filter(idPredicate).findAny().orElse(null);
    }

    @Override
    public List<Customer> findAll() {
        return customers;
    }

    @Override
    public void deleteById(int id) {
        customers.removeIf(x -> Objects.equals(x.getId(), id));
    }

    @Override
    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            //find max id
            long maxId = customers.stream().mapToLong(Customer::getId).max().orElse(0);
            customer.setId((int) (maxId + 1));
        } else {
            customers.removeIf(x -> Objects.equals(x.getId(), customer.getId()));
        }
        customers.add(customer);
        customers.sort(Comparator.comparingInt(Customer::getId));
        return customer;
    }

    @Override
    public List<Beer> getCustomerBeers(Integer customerId) {
        List<Beer> beers = new ArrayList<>();
        beers.add(Beer.builder().id(0).beerName("Mango Bobs").beerStyle(BeerStyleEnum.ALE).upc(BeerUPC.BEER_1_UPC).quantityOnHand(100).price(new BigDecimal("34.8")).build());
        beers.add(Beer.builder().id(1).beerName("Galaxy Cat").beerStyle(BeerStyleEnum.PALE_ALE).upc(BeerUPC.BEER_2_UPC).quantityOnHand(200).price(new BigDecimal("78.8")).build());
        beers.add(Beer.builder().id(2).beerName("No Hammers On The Bar").beerStyle(BeerStyleEnum.WHEAT).upc(BeerUPC.BEER_3_UPC).quantityOnHand(150).price(new BigDecimal("65.9")).build());
        return beers;
    }

    @Override
    public List<Customer> findByCityName(String cityName) {
        throw new UnsupportedOperationException("Operation not allowed for this case");
    }

    @Override
    public Customer updateCustomerWithRollback(Customer customer) {
        throw new UnsupportedOperationException("Operation not allowed for this case");
    }

    @Override
    public Customer updateCustomerNameById(Integer id, String name) {
        throw new UnsupportedOperationException("Operation not allowed for this case");
    }

}
