package com.vcube.AddressService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.AddressService.Response.AddressResonse;
import com.vcube.AddressService.Service.AddressService;

@RestController
@RequestMapping("/api/v1")
public class AddressController {
	@Autowired
	AddressService addressService;

	@GetMapping("/getAddress/{id}")
	AddressResonse getAddressEmployeeById(@PathVariable("id") int id) {
		return addressService.getAddressById(id);
	}

}
