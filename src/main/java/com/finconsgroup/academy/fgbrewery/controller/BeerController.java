package com.finconsgroup.academy.fgbrewery.controller;

import com.finconsgroup.academy.fgbrewery.api.BeerApi;
import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.exception.NotFoundException;
import com.finconsgroup.academy.fgbrewery.service.BeerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Scope;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Slf4j
@RestController
@RequestMapping(value = "api/v1/beers")
@Validated
@AllArgsConstructor
public class BeerController implements BeerApi {

    private final BeerService beerService;

    @Override
    public ResponseEntity<List<Beer>> getBeersByNameAndStyle(String beerName, BeerStyleEnum beerStyle) throws NotFoundException {

        List<Beer> beers = beerService.listBeers(beerName, beerStyle);

        if (CollectionUtils.isEmpty(beers)) {
            throw new NotFoundException("beer list is empty");
        }

        for (Beer beer : beers) {
            Integer beerId = beer.getId();
            Link selfLink = linkTo(BeerController.class).slash(beerId).withSelfRel();
            beer.add(selfLink);
        }

        return new ResponseEntity<>(beers, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Beer> getBeerById(Integer beerId) throws NotFoundException {
        Beer beer = beerService.getById(beerId);

        if (beer == null) {
            throw new NotFoundException(String.format("Nessuna birra trovata con id %s !", beerId));
        }

        return new ResponseEntity<>(beer, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<String> deleteBeer(Integer beerId) {
        beerService.deleteBeerById(beerId);
        return new ResponseEntity<>("Beer" + beerId + " deleted", HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Beer> createBeer(Beer beer) {
        Beer newBeer = beerService.saveNewBeer(beer);

        newBeer.add(linkTo(methodOn(BeerController.class)
                .deleteBeer(beer.getId()))
                .withRel("deleteBeer"));

        return new ResponseEntity<>(newBeer, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<Beer> updateBeer(Beer beer) {
        Beer updatedBeer = beerService.updateBeer(beer);
        return new ResponseEntity<>(updatedBeer, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Beer> updateBeerPrice(Integer beerId, BigDecimal price) {
        Beer updatedBeer = beerService.updateBeerPrice(beerId, price);
        return new ResponseEntity<>(updatedBeer, HttpStatus.OK);
    }

}
