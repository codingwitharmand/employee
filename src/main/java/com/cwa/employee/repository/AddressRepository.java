package com.cwa.employee.repository;

import com.cwa.employee.entity.Address;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends CrudRepository<Address, Long> {
    List<Address> findAllByCity(String city);
    Optional<Address> findByStreetAndCity(String street, String city);
}
