package com.finconsgroup.academy.fgbrewery.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.hateoas.RepresentationModel;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CustomerAddress extends RepresentationModel<CustomerAddress> {

    private @Max(1000) @Min(0) Integer id;
    private @Size(max = 100) String nation;
    private @Size(max = 100) String city;
    private @Size(max = 5) String zipCode;
    private @Size(max = 100) String street;
}
