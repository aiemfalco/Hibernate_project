package com.finconsgroup.academy.fgbrewery.domain.db;

import com.finconsgroup.academy.fgbrewery.domain.db.key.OrderKey;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="ORDER")
public class OrderDto {

    @EmbeddedId
    private OrderKey id;

    @CreatedDate
    private LocalDateTime orderTime;

    @JoinColumn
    @ManyToOne
    @MapsId("beerId")
    private BeerDto beerDto;

    @JoinColumn
    @ManyToOne
    @MapsId ("customerId")
    private CustomerDto customerDto;

    @Version
    private Long version;
}
