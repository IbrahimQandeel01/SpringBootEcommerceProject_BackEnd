package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.exceptions.ResourceNotFoundException;
import com.ecommerce.Ecommerce_Project.model.Address;
import com.ecommerce.Ecommerce_Project.model.User;
import com.ecommerce.Ecommerce_Project.payload.AddressDTO;
import com.ecommerce.Ecommerce_Project.repository.AddressRepo;
import com.ecommerce.Ecommerce_Project.repository.UserRepository;
import com.ecommerce.Ecommerce_Project.util.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImp implements AddressService {

    @Autowired
    private AddressRepo addressRepo ;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    AuthUtil authUtil;

    @Autowired
    private UserRepository userRepo;

    @Override
    public void createAddress(AddressDTO addressDTO) {
        User user = authUtil.loggedInUser();
        List<Address> addresses = user.getAddresses();

        Address address = new Address() ;
        address = modelMapper.map(addressDTO, Address.class);

        addresses.add(address);
        user.setAddresses(addresses);
        address.setUser(user);

        addressRepo.save(address);
    }

    @Override
    public List<AddressDTO> getAllAddresses() {
        List<Address> addresses = addressRepo.findAll();
        List<AddressDTO> addressDTOs = addresses.stream()
                .map(address ->
                        modelMapper.map(address,AddressDTO.class)).toList();
        return addressDTOs;
    }

    @Override
    public AddressDTO getAddressById(Long addressId) {
        Address address = addressRepo.findById(addressId)
                .orElseThrow(()-> new ResourceNotFoundException("Address not found with id: " + addressId));

        return modelMapper.map(address,AddressDTO.class);
    }

    @Override
    public List<AddressDTO> getUserAddress() {
        User user = authUtil.loggedInUser();
        List<Address> addresses = user.getAddresses();
        if(addresses.isEmpty()){
            throw new ResourceNotFoundException("There are No Address for this user");
        }
        List<AddressDTO> addressDTOs = addresses.stream()
                .map(address ->
                        modelMapper.map(address,AddressDTO.class)).toList();
        return addressDTOs;
    }

//    @Override
//    public AddressDTO updateAddress(Long addressId, AddressDTO addressDTO) {
//        Address oldAddress = addressRepo.findById(addressId)
//                .orElseThrow(()-> new ResourceNotFoundException("Address not found with id: " + addressId));
//
//        Address newAddress = modelMapper.map(addressDTO, Address.class) ;
//        newAddress.setAddressId(oldAddress.getAddressId()) ;
//        return modelMapper.map(addressRepo.save(newAddress),AddressDTO.class) ;
//    }

    @Override
    public AddressDTO updateAddress(Long addressId, AddressDTO addressDTO) {
        Address addressFromDatabase = addressRepo.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id: " + addressId));

        addressFromDatabase.setCity(addressDTO.getCity());
        addressFromDatabase.setPincode(addressDTO.getPincode());
        addressFromDatabase.setState(addressDTO.getState());
        addressFromDatabase.setCountry(addressDTO.getCountry());
        addressFromDatabase.setStreet(addressDTO.getStreet());
        addressFromDatabase.setBuildingName(addressDTO.getBuildingName());

        Address updatedAddress = addressRepo.save(addressFromDatabase);

        User user = addressFromDatabase.getUser();
        user.getAddresses().removeIf(address -> address.getAddressId().equals(addressId));
        user.getAddresses().add(updatedAddress);
        userRepo.save(user);

        return modelMapper.map(updatedAddress, AddressDTO.class);
    }

    @Override
//    public void deleteAddress(Long addressId) {
//        Address existingAddress = addressRepo.findById(addressId)
//                .orElseThrow(()-> new ResourceNotFoundException("Address not found with id: " + addressId));
//
//        addressRepo.delete(existingAddress);
//    }
    public void deleteAddress(Long addressId) {
        Address addressFromDatabase = addressRepo.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id: " + addressId));

        User user = addressFromDatabase.getUser();
        user.getAddresses().removeIf(address -> address.getAddressId().equals(addressId));
        userRepo.save(user);

        addressRepo.delete(addressFromDatabase);

    }


}
