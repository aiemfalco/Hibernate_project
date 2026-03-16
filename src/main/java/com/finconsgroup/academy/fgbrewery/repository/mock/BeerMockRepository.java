package com.finconsgroup.academy.fgbrewery.repository.mock;

import com.finconsgroup.academy.fgbrewery.bootstrap.BeerLoader;
import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.repository.BeerRepository;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

@Component
public class BeerMockRepository implements BeerRepository {

    private final List<Beer> beerList;

    public BeerMockRepository(BeerLoader beerLoader) {
        this.beerList = beerLoader.getBeerList();
    }

    @Override
    public List<Beer> findAllByBeerName(String beerName) {
        Predicate<Beer> sameBeerName = (x) -> x.getBeerName().equalsIgnoreCase(beerName);
        return beerList.stream().filter(sameBeerName).toList();
    }

    @Override
    public List<Beer> findAllByBeerStyle(BeerStyleEnum beerStyle) {
        Predicate<Beer> sameBeerStyle = (x) -> x.getBeerStyle() == (beerStyle);
        return beerList.stream().filter(sameBeerStyle).toList();
    }

    @Override
    public List<Beer> findAllByBeerNameAndBeerStyle(String beerName, BeerStyleEnum beerStyle) {
        Predicate<Beer> sameBeerNameAndStyle = (x) -> (x.getBeerName().equalsIgnoreCase(beerName) && x.getBeerStyle() == (beerStyle));
        return beerList.stream().filter(sameBeerNameAndStyle).toList();
    }

    @Override
    public List<Beer> findAll() {
        return beerList;
    }


    @Override
    public void deleteById(int id) {
        beerList.removeIf(x -> Objects.equals(x.getId(), id));
    }

    @Override
    public Beer findById(int id) {
        Predicate<Beer> idPredicate = (x) -> x.getId() == id;
        return beerList.stream().filter(idPredicate).findAny().orElse(null);
    }

    @Override
    public Beer save(Beer beer) {
        if (beer.getId() == null) {
            //find max id
            long maxId = beerList.stream().mapToLong(Beer::getId).max().orElse(0);
            beer.setId((int) (maxId + 1));
        } else {
            beerList.removeIf(x -> Objects.equals(x.getId(), beer.getId()));
        }
        beerList.add(beer);
        beerList.sort(Comparator.comparingInt(Beer::getId));
        return beer;
    }

}
