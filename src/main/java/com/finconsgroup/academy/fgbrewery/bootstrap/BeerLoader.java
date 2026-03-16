package com.finconsgroup.academy.fgbrewery.bootstrap;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.domain.Customer;
import com.finconsgroup.academy.fgbrewery.repository.db.BeerDbFacade;
import com.finconsgroup.academy.fgbrewery.repository.db.CustomerDbFacade;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Component
public class BeerLoader {

    private final List<Beer> beerList = new ArrayList<>();
    private final List<Customer> customerList = new ArrayList<>();

    BeerDbFacade beerDbFacade;
    CustomerDbFacade customerDbFacade;

    public BeerLoader(BeerDbFacade beerDbFacade, CustomerDbFacade customerDbFacade) {
        this.beerDbFacade = beerDbFacade;
        this.customerDbFacade = customerDbFacade;
        loadBeers(generateBeer());
        loadCustomer(generateCustomer());
        saveBeersOnDb(beerList);
        saveCustomersOnDb(customerList);
    }


    private List<Customer> generateCustomer() {
        List<Customer> customers = new ArrayList<>();
        customers.add(Customer.builder().id(0).name("Customer0").build());
        customers.add(Customer.builder().id(1).name("Customer1").build());
        customers.add(Customer.builder().id(2).name("Customer2").build());
        return customers;
    }


    private void loadCustomer(final List<Customer> customers) {
        this.customerList.addAll(customers);
    }

    private List<Beer> generateBeer() {
        List<Beer> beers = new ArrayList<>();
        Random random = new Random();
        beers.add(Beer.builder().id(0).beerName("Mango Bobs").beerStyle(BeerStyleEnum.ALE).upc(BeerUPC.BEER_1_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(1).beerName("Galaxy Cat").beerStyle(BeerStyleEnum.PALE_ALE).upc(BeerUPC.BEER_2_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(2).beerName("No Hammers On The Bar").beerStyle(BeerStyleEnum.WHEAT).upc(BeerUPC.BEER_3_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(3).beerName("Blessed").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_4_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(4).beerName("Adjunct Trail").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_5_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(5).beerName("Very GGGreenn").beerStyle(BeerStyleEnum.IPA).upc(BeerUPC.BEER_6_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(6).beerName("Double Barrel Hunahpu's").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_7_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(7).beerName("Very Hazy").beerStyle(BeerStyleEnum.IPA).upc(BeerUPC.BEER_8_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(8).beerName("SR-71").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_9_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(9).beerName("Pliny the Younger").beerStyle(BeerStyleEnum.IPA).upc(BeerUPC.BEER_10_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(10).beerName("Blessed").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_11_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(11).beerName("King Krush").beerStyle(BeerStyleEnum.IPA).upc(BeerUPC.BEER_12_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(12).beerName("PBS Porter").beerStyle(BeerStyleEnum.PORTER).upc(BeerUPC.BEER_13_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(13).beerName("Pinball Porter").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_14_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(14).beerName("Golden Budda").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_15_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(15).beerName("Grand Central Red").beerStyle(BeerStyleEnum.LAGER).upc(BeerUPC.BEER_16_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(16).beerName("Pac-Man").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_17_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(17).beerName("Ro Sham Bo").beerStyle(BeerStyleEnum.IPA).upc(BeerUPC.BEER_18_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(18).beerName("Summer Wheatly").beerStyle(BeerStyleEnum.WHEAT).upc(BeerUPC.BEER_19_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(19).beerName("Java Jill").beerStyle(BeerStyleEnum.LAGER).upc(BeerUPC.BEER_20_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(20).beerName("Bike Trail Pale").beerStyle(BeerStyleEnum.PALE_ALE).upc(BeerUPC.BEER_21_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(21).beerName("N.Z.P").beerStyle(BeerStyleEnum.IPA).upc(BeerUPC.BEER_22_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(22).beerName("Stawberry Blond").beerStyle(BeerStyleEnum.WHEAT).upc(BeerUPC.BEER_23_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(23).beerName("Loco").beerStyle(BeerStyleEnum.PORTER).upc(BeerUPC.BEER_24_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(24).beerName("Spocktoberfest").beerStyle(BeerStyleEnum.STOUT).upc(BeerUPC.BEER_25_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(25).beerName("Beach Blond Ale").beerStyle(BeerStyleEnum.ALE).upc(BeerUPC.BEER_26_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(26).beerName("Bimini Twist IPA").beerStyle(BeerStyleEnum.IPA).upc(BeerUPC.BEER_27_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(27).beerName("Rod Bender Red Ale").beerStyle(BeerStyleEnum.ALE).upc(BeerUPC.BEER_28_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(28).beerName("Floating Dock").beerStyle(BeerStyleEnum.SAISON).upc(BeerUPC.BEER_29_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        beers.add(Beer.builder().id(29).beerName("El Hefe").beerStyle(BeerStyleEnum.WHEAT).upc(BeerUPC.BEER_30_UPC).quantityOnHand(random.nextInt(5000)).price(new BigDecimal(random.nextInt(10000))).build());
        return beers;
    }

    private void loadBeers(final List<Beer> beers) {
        this.beerList.addAll(beers);
    }


    private void saveBeersOnDb(final List<Beer> beers) {
        beers.forEach(beer -> {
            beer.setId(null);
            beerDbFacade.save(beer);
        });
    }

    private void saveCustomersOnDb(List<Customer> customerList) {
        customerList.forEach(customer -> {
            customer.setId(null);
            customerDbFacade.save(customer);
        });
    }
}