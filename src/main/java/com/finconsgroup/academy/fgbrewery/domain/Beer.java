package com.finconsgroup.academy.fgbrewery.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.annotation.ReadOnlyProperty;
import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beer extends RepresentationModel<Beer> {

    private @Max(1000)
    @Min(0) Integer id;
    private @Size(max = 25) String beerName;
    private BeerStyleEnum beerStyle;
    private String upc;
    private Integer quantityOnHand;
    private BigDecimal price;
    private Timestamp createdDate;
    private Timestamp lastModifiedDate;

}
