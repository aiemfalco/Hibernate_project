package com.finconsgroup.academy.fgbrewery.domain.db;

import com.finconsgroup.academy.fgbrewery.domain.Customer;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table (name="CUSTOMER_ADDRESS")
public class CustomerAddressDto {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String nation;

    @Column
    private String city;

    @Column
    private String zipCode;

    @Column
    private String street;

    @Version
    private Long version;

    @ManyToOne (fetch = FetchType.EAGER) //default type in case of child to father
    @JoinColumn (nullable = false)
    private CustomerDto customerDto;

}
