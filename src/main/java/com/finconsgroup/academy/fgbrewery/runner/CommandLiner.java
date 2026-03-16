//package com.finconsgroup.academy.fgbrewery.runner;
//
//import com.finconsgroup.academy.fgbrewery.domain.Beer;
//import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
//import com.finconsgroup.academy.fgbrewery.domain.Customer;
//import com.finconsgroup.academy.fgbrewery.service.BeerService;
//import com.finconsgroup.academy.fgbrewery.service.CustomerService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.math.BigDecimal;
//
//@Slf4j
//@Component
//public class CommandLiner implements CommandLineRunner {
//
//    private static BeerService beerService;
//    private static CustomerService customerService;
//
//    public CommandLiner(BeerService beerService, CustomerService customerService) {
//        this.beerService = beerService;
//        this.customerService = customerService;
//    }
//
//    @Override
//    public void run(String... args) {
//        /******************************************* BEER *************************************************/
//
//        //estrai tutte le birre
//        log.info("--> estrai tutte le birre");
//        beerService.listBeers(null, null).forEach(s -> log.info("{}", s));
//        log.info("*************************************************************************************\n");
//
//        //estrai birra per nome
//        log.info("--> estrai per nome");
//        beerService.listBeers("Galaxy Cat", null).forEach(s -> log.info("{}", s));
//        log.info("*************************************************************************************\n");
//
//        //estrai birra per style
//        log.info("--> estrai per style");
//        beerService.listBeers(null, BeerStyleEnum.PALE_ALE).forEach(s -> log.info("{}", s));
//        log.info("*************************************************************************************\n");
//
//        //estrai birra per style e nome
//        log.info("--> estrai per style e nome");
//        beerService.listBeers("Galaxy Cat", BeerStyleEnum.PALE_ALE).forEach(s -> log.info("{}", s));
//        log.info("*************************************************************************************\n");
//
//        //estrai birra per id
//        log.info("--> estrai per id");
//        log.info("{}", beerService.getById(1));
//        log.info("*************************************************************************************\n");
//
//        //salva una birra
//        log.info("--> salva");
//        log.info("{}", beerService.saveNewBeer(Beer.builder().beerName("The brand new beer").beerStyle(BeerStyleEnum.PALE_ALE).upc("848495773171").quantityOnHand(11).price(new BigDecimal(10)).build()));
//        log.info("*************************************************************************************\n");
//
//        //aggiorna una birra
//        log.info("--> update");
//        log.info("{}", beerService.updateBeer(Beer.builder().id(30).beerName("The brand new beer 2").beerStyle(BeerStyleEnum.PALE_ALE).upc("848495773171").quantityOnHand(11).price(new BigDecimal(10)).build()));
//        log.info("*************************************************************************************\n");
//
//        //aggiorna il prezzo di una birra
//        log.info("--> update beer price");
//        log.info("{}", beerService.updateBeerPrice(30, new BigDecimal(200)));
//        log.info("*************************************************************************************\n");
//
//        //cancella una birra
//        log.info("--> delete");
//        beerService.deleteBeerById(30);
//        log.info("*************************************************************************************\n");
//
//        //estrai tutte le birre
//        log.info("--> estrai tutte le birre");
//        beerService.listBeers(null, null).forEach(s -> log.info("{}", s));
//        log.info("*************************************************************************************\n");
//
//        /******************************************* CUSTOMER *************************************************/
//        //estrai tutti i customer
//        log.info("--> estrai tutti i customer");
//        customerService.getAllCustomers().forEach(s -> log.info("{}", s));
//        log.info("*************************************************************************************\n");
//
//        //estrai un customer
//        log.info("--> estrai per id");
//        log.info("{}", customerService.getCustomerById(1));
//        log.info("*************************************************************************************\n");
//
//        //salva un customer
//        log.info("--> salva");
//        log.info("{}", customerService.saveNewCustomer(Customer.builder().id(3).name("Customer3").build()));
//        log.info("*************************************************************************************\n");
//
//        //aggiorna un customer
//        log.info("--> update");
//        log.info("{}", customerService.updateCustomer(3, "Customer33"));
//        log.info("*************************************************************************************\n");
//
//        //cancella un customer
//        log.info("--> delete");
//        customerService.deleteCustomerById(2);
//        log.info("*************************************************************************************\n");
//
//        //estrai tutti i customer
//        log.info("--> estrai tutti i customer");
//        customerService.getAllCustomers().forEach(s -> log.info("{}", s));
//        log.info("*************************************************************************************\n");
//    }
//
//}
