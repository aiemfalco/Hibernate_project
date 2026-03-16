package com.finconsgroup.academy.fgbrewery.repository.db.mapper;

import com.finconsgroup.academy.fgbrewery.domain.Customer;
import com.finconsgroup.academy.fgbrewery.domain.db.CustomerDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    List<Customer> toCustomerList(List<CustomerDto> customerDtoList);

    @Mapping(target="customerAddresses", source= "customerAddressDtos")
    Customer toCustomer(CustomerDto customerDto);

    @Mapping(target="customerAddressDtos", source= "customerAddresses")
    CustomerDto toCustomerDto(Customer customer);

}
