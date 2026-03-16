package com.finconsgroup.academy.fgbrewery.domain;

import com.finconsgroup.academy.fgbrewery.api.CustomerApi;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.util.List;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends RepresentationModel<Customer> {

    private @Max(1000) @Min(0) Integer id;
    private @Size(max = 30) String name;

    @Nullable private List<CustomerAddress> customerAddresses;

}
