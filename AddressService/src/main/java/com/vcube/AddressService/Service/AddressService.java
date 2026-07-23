package com.vcube.AddressService.Service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.AddressService.Model.Address;
import com.vcube.AddressService.Repository.AddressRepository;
import com.vcube.AddressService.Response.AddressResonse;

@Service
public class AddressService {

	@Autowired
	AddressRepository addressRepository;

	@Autowired
	ModelMapper modelMapper;

	public AddressResonse getAddressById(int id) {
		Optional<Address> Address = addressRepository.findById(id);
		AddressResonse addressResonse = modelMapper.map(Address, AddressResonse.class);
		return addressResonse;
	}
}
