package com.finconsgroup.academy.fgbrewery.service;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;

import java.math.BigDecimal;
import java.util.List;

public interface BeerService {

    List<Beer> listBeers(String beerName, BeerStyleEnum beerStyle);

    Beer getById(int beerId);

    Beer saveNewBeer(Beer beerDto);

    Beer updateBeer(Beer beerDto);

    Beer updateBeerPrice(Integer beerId, BigDecimal price);

    void deleteBeerById(int beerId);
	
}
