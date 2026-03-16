package com.finconsgroup.academy.fgbrewery.domain.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "BEER")
@Getter
@Setter
public class BeerDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @CreationTimestamp
    @Column(name = "CREATED_DATE", nullable = false, updatable = false )
    private Timestamp createdDate;

    @UpdateTimestamp
    @Column(name = "LAST_MODIFIED_DATE")
    private Timestamp lastModifiedDate;

    @Version
    @Column(name = "VERSION")
    private Long version;

    @Column(name = "BEER_NAME", nullable = false, length = 255)
    private String beerName;

    @Column(name = "BEER_STYLE")
    private String beerStyle;

    @Column(name = "MIN_ON_HAND")
    private Integer minOnHand;

    @Column(name = "PRICE", precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "UPC", unique = true, length = 50)
    private String upc;

    @OneToMany (mappedBy = "beerDto")
    private List<OrderDto> orders;

}