package com.finconsgroup.academy.fgbrewery.domain.db.key;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode
public class OrderKey {

    @Column(name="beer_id")
    private Integer beerId;

    @Column(name="customer_id")
    private Integer customerId;
}
