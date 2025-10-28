package com.ibrahimayhan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibrahimayhan.entites.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

}
