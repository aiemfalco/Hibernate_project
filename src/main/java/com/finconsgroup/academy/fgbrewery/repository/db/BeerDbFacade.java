package com.finconsgroup.academy.fgbrewery.repository.db;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.domain.db.BeerDto;
import com.finconsgroup.academy.fgbrewery.repository.BeerRepository;
import com.finconsgroup.academy.fgbrewery.repository.db.mapper.BeerMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// new layer between frontend(API) and repository(DB) that works with JPA, so here we map beerDto in beer to send to the api
@Component
public class BeerDbFacade implements BeerRepository {

    private final BeerDbRepository beerDbRepository;

    public BeerDbFacade(BeerDbRepository beerDbRepository) {
        this.beerDbRepository = beerDbRepository;
    }

    @Override
    public List<Beer> findAllByBeerName(String beerName) {
        return BeerMapper.INSTANCE.toBeerList(beerDbRepository.findByBeerNameOrderByBeerNameAsc(beerName));
    }

    @Override
    public List<Beer> findAllByBeerStyle(BeerStyleEnum beerStyle) {
        return BeerMapper.INSTANCE.toBeerList(beerDbRepository.findByBeerNameOrderByBeerNameAsc(beerStyle.name()));
    }

    @Override
    public List<Beer> findAllByBeerNameAndBeerStyle(String beerName, BeerStyleEnum beerStyle) {
        return BeerMapper.INSTANCE.toBeerList(beerDbRepository.findByBeerNameAndBeerStyle(beerName, beerStyle.name()));
    }

    @Override
    public List<Beer> findAll() {
        return  BeerMapper.INSTANCE.toBeerList(beerDbRepository.findAll());
    }

    @Override
    public void deleteById(int id) {
        beerDbRepository.deleteById(id);
    }

    @Override
    public Beer findById(int id) {
        Optional<BeerDto> beerDtoOptional = beerDbRepository.findById(id);
        return beerDtoOptional.map(BeerMapper.INSTANCE::toBeer).orElse(null);
    }

    @Override
    public Beer save(Beer beer) {
        BeerDto beerDto = BeerMapper.INSTANCE.toBeerDto(beer);
        BeerDto beerDtoSaved = beerDbRepository.save(beerDto);
        return BeerMapper.INSTANCE.toBeer(beerDtoSaved);
    }

}
