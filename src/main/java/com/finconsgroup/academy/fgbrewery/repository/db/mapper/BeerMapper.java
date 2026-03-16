package com.finconsgroup.academy.fgbrewery.repository.db.mapper;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.db.BeerDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface BeerMapper {

    BeerMapper INSTANCE = Mappers.getMapper(BeerMapper.class);

    @Mapping(target = "minOnHand", source = "quantityOnHand")
    BeerDto toBeerDto(Beer beer);

    @Mapping(target = "quantityOnHand", source = "minOnHand")
    Beer toBeer(BeerDto beerDto);

    List<Beer> toBeerList(List<BeerDto> beerDtoList);



}
