package com.finconsgroup.academy.fgbrewery.repository;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;

import java.util.List;

public interface BeerRepository {

    List<Beer> findAllByBeerName(String beerName);

    List<Beer> findAllByBeerStyle(BeerStyleEnum beerStyle);

    List<Beer> findAllByBeerNameAndBeerStyle(String beerName, BeerStyleEnum beerStyle);

    List<Beer> findAll();

    void deleteById(int id);

    Beer findById(int id);

    Beer save(Beer beer);

}
