package com.finconsgroup.academy.fgbrewery.repository.db;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.domain.db.BeerDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BeerDbRepository extends JpaRepository<BeerDto, Integer> {

    //derived queries
    List<BeerDto> findByBeerNameOrderByBeerNameAsc(String name);

    List<BeerDto> findByBeerStyle(String style);

    List<BeerDto> findByBeerNameAndBeerStyle(String name, String style);

}
