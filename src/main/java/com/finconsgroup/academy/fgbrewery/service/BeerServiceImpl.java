package com.finconsgroup.academy.fgbrewery.service;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.repository.BeerRepository;
import com.finconsgroup.academy.fgbrewery.repository.mock.BeerMockRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;


@Service
public class BeerServiceImpl implements BeerService {

    private final BeerRepository beerRepository;

    public BeerServiceImpl(@Qualifier("beerDbFacade") BeerRepository beerRepository) {
        this.beerRepository = beerRepository;
    }

    @Override
    public List<Beer> listBeers(String beerName, BeerStyleEnum beerStyle) {
        List<Beer> beerList;

        if (beerName != null && !beerName.equalsIgnoreCase("") && beerStyle != null) {
            beerList = beerRepository.findAllByBeerNameAndBeerStyle(beerName, beerStyle);
        } else if (beerName != null && !beerName.equalsIgnoreCase("") && beerStyle == null) {
            //search beer_service name
            beerList = beerRepository.findAllByBeerName(beerName);
        } else if ((beerName == null || beerName.equalsIgnoreCase("")) && beerStyle != null) {
            //search beer_service style
            beerList = beerRepository.findAllByBeerStyle(beerStyle);
        } else {
            beerList = beerRepository.findAll();
        }

        return beerList;

    }

    @Override
    public Beer getById(int beerId) {
        return beerRepository.findById(beerId);
    }

    @Override
    public Beer saveNewBeer(Beer beerDto) {
        return beerRepository.save(beerDto);
    }

    @Override
    public Beer updateBeer(Beer beerDto) {
        Beer beer = beerRepository.findById(beerDto.getId());
        if (beer == null) {
            return null;
        }
        beer.setBeerName(beerDto.getBeerName());
        beer.setBeerStyle(beerDto.getBeerStyle());
        beer.setPrice(beerDto.getPrice());
        beer.setUpc(beerDto.getUpc());

        return beerRepository.save(beer);

    }

    @Override
    public Beer updateBeerPrice(Integer beerId, BigDecimal price) {
        Beer beer = beerRepository.findById(beerId);
        if (beer == null) {
            return null;
        }
        beer.setPrice(price);
        return beerRepository.save(beer);
    }

    @Override
    public void deleteBeerById(int beerId) {
        beerRepository.deleteById(beerId);
    }

}
