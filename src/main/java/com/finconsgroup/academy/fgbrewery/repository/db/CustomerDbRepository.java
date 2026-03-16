package com.finconsgroup.academy.fgbrewery.repository.db;

import com.finconsgroup.academy.fgbrewery.domain.Customer;
import com.finconsgroup.academy.fgbrewery.domain.db.CustomerDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerDbRepository extends JpaRepository<CustomerDto, Integer> {

    @Query(value = "SELECT c FROM CustomerDto c join c.customerAddressDtos a WHERE a.city = ?1")
    List<CustomerDto> findByCityName(String cityName);

}
