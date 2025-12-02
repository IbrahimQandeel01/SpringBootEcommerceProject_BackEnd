package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.payload.AddressDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface AddressService {

    void createAddress(@Valid AddressDTO addressDTO);

    List<AddressDTO> getAllAddresses();

    AddressDTO getAddressById(Long addressId);

    List<AddressDTO> getUserAddress();

    AddressDTO updateAddress(Long addressId, @Valid AddressDTO addressDTO);

    void deleteAddress(Long addressId);
}
