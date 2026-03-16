package com.finconsgroup.academy.fgbrewery.domain.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="CUSTOMER")
@Getter
@Setter
public class CustomerDto {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    @Column(name="name")
    private  String name;

    @Version
    @Column(name = "version")
    private Long version;

    @OneToMany (mappedBy = "customerDto", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<CustomerAddressDto> customerAddressDtos;

    @OneToMany(mappedBy = "customerDto")
    private List<OrderDto> orderDtos;

}
