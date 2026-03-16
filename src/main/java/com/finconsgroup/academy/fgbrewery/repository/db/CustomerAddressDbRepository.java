package com.finconsgroup.academy.fgbrewery.repository.db;

import com.finconsgroup.academy.fgbrewery.domain.db.CustomerAddressDto;
import com.finconsgroup.academy.fgbrewery.domain.db.CustomerDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerAddressDbRepository extends JpaRepository<CustomerAddressDto, Integer> {}
