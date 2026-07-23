package com.vcube.AddressService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.AddressService.Model.Address;

public interface AddressRepository extends JpaRepository<Address,Integer>{

}
