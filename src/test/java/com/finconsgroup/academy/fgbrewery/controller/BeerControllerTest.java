package com.finconsgroup.academy.fgbrewery.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finconsgroup.academy.fgbrewery.domain.Beer;
import com.finconsgroup.academy.fgbrewery.domain.BeerStyleEnum;
import com.finconsgroup.academy.fgbrewery.repository.mock.BeerMockRepository;
import com.finconsgroup.academy.fgbrewery.service.BeerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BeerController.class)
@Import(BeerServiceImpl.class)
class BeerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BeerMockRepository beerRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Beer beer1;
    private Beer beer2;
    private Beer beer3;

    @BeforeEach
    void setup() {

        beer1 = new Beer();
        beer1.setId(1);
        beer1.setBeerName("IPA");
        beer1.setBeerStyle(BeerStyleEnum.ALE);
        beer1.setPrice(BigDecimal.valueOf(5.50));
        beer1.setUpc("111111");

        beer2 = new Beer();
        beer2.setId(2);
        beer2.setBeerName("Stout");
        beer2.setBeerStyle(BeerStyleEnum.STOUT);
        beer2.setPrice(BigDecimal.valueOf(6.20));
        beer2.setUpc("222222");

        beer3 = new Beer();
        beer3.setId(3);
        beer3.setBeerName("Lager");
        beer3.setBeerStyle(BeerStyleEnum.LAGER);
        beer3.setPrice(BigDecimal.valueOf(4.80));
        beer3.setUpc("333333");
    }

    @Test
    void testGetAllBeers() throws Exception {

        when(beerRepository.findAll()).thenReturn(List.of(beer1, beer2, beer3));

        mockMvc.perform(get("/api/v1/beers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].beerName").value("IPA"))
                .andExpect(jsonPath("$[1].beerName").value("Stout"))
                .andExpect(jsonPath("$[2].beerName").value("Lager"));

        verify(beerRepository).findAll();
    }

    @Test
    void testGetBeerById() throws Exception {

        when(beerRepository.findById(1)).thenReturn(beer1);

        mockMvc.perform(get("/api/v1/beers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.beerName").value("IPA"))
                .andExpect(jsonPath("$.beerStyle").value("ALE"))
                .andExpect(jsonPath("$.price").value(5.50));

        verify(beerRepository).findById(1);
    }

    @Test
    void testCreateBeer() throws Exception {

        Beer newBeer = new Beer();
        newBeer.setBeerName("Pilsner");
        newBeer.setBeerStyle(BeerStyleEnum.LAGER);
        newBeer.setPrice(BigDecimal.valueOf(5.10));
        newBeer.setUpc("444444");

        Beer savedBeer = new Beer();
        savedBeer.setId(4);
        savedBeer.setBeerName("Pilsner");
        savedBeer.setBeerStyle(BeerStyleEnum.LAGER);
        savedBeer.setPrice(BigDecimal.valueOf(5.10));
        savedBeer.setUpc("444444");

        when(beerRepository.save(any())).thenReturn(savedBeer);

        mockMvc.perform(post("/api/v1/beers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newBeer)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(4))
                .andExpect(jsonPath("$.beerName").value("Pilsner"))
                .andExpect(jsonPath("$.beerStyle").value("LAGER"))
                .andExpect(jsonPath("$.price").value(5.10));

        verify(beerRepository).save(any());
    }

    @Test
    void testUpdateBeerPrice() throws Exception {

        when(beerRepository.findById(1)).thenReturn(beer1);

        beer1.setPrice(BigDecimal.valueOf(6));

        when(beerRepository.save(any())).thenReturn(beer1);

        mockMvc.perform(patch("/api/v1/beers")
                        .param("beerId", "1")
                        .param("price", "6"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(6));

        verify(beerRepository).findById(1);
        verify(beerRepository).save(any());
    }

    @Test
    void testDeleteBeer() throws Exception {

        mockMvc.perform(delete("/api/v1/beers/1"))
                .andExpect(status().isOk());

        verify(beerRepository).deleteById(1);
    }
}