package com.finconsgroup.academy.fgbrewery.api;

import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.exception.NotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RequestMapping("/default")
public interface BeerApi {

    @GetMapping()
    ResponseEntity<List<Beer>> getBeersByNameAndStyle(@RequestParam(required = false) @Size(max = 20) String beerName, @RequestParam(required=false) BeerStyleEnum beerStyle) throws NotFoundException;

    @GetMapping("/{beerId}")
    ResponseEntity<Beer> getBeerById(@PathVariable @Max(1000) @Min(0) Integer beerId) throws NotFoundException;

    @DeleteMapping("/{beerId}")
    ResponseEntity<String> deleteBeer(@PathVariable @Max(1000) @Min(0) Integer beerId);

    @PostMapping
    ResponseEntity<Beer> createBeer(@Valid @RequestBody Beer beer);

    @PutMapping
    ResponseEntity<Beer> updateBeer(@Valid @RequestBody Beer beer);

    @PatchMapping
    ResponseEntity<Beer> updateBeerPrice(@RequestParam @Max(1000) @Min(0) Integer beerId, @RequestParam BigDecimal price);

}
