package com.ecommerce.Ecommerce_Project.conroller;

import com.ecommerce.Ecommerce_Project.payload.AddressDTO;
import com.ecommerce.Ecommerce_Project.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AddressController {

    @Autowired
    AddressService addressService ;

    @PostMapping("/address/create")
    public ResponseEntity<String> addAddress(@Valid @RequestBody AddressDTO addressDTO) {
        addressService.createAddress(addressDTO) ;
        return new ResponseEntity<>("Success", HttpStatus.CREATED) ;
    }

    @GetMapping("/addresses")
    public ResponseEntity<List<AddressDTO>> getAllAddresses(){
        List<AddressDTO> addressDTOs = new ArrayList<>();
        addressDTOs = addressService.getAllAddresses();
        return new ResponseEntity<>(addressDTOs, HttpStatus.OK);
    }

    @GetMapping("/address/{addressId}")
    public ResponseEntity<AddressDTO> getAddressById(@PathVariable("addressId") Long addressId){
        AddressDTO addressDTO = addressService.getAddressById(addressId);
        return new ResponseEntity<>(addressDTO, HttpStatus.OK);
    }

    @GetMapping("users/addresses")
    public ResponseEntity<List<AddressDTO>> getUserAddress(){
        List<AddressDTO> addressDTOs = new ArrayList<>();
        addressDTOs = addressService.getUserAddress();
        return new ResponseEntity<>(addressDTOs, HttpStatus.OK);
    }

    @PutMapping("/address/{addressId}")
    public ResponseEntity<String> updateAddress(@PathVariable("addressId") Long addressId,
                                                @Valid @RequestBody AddressDTO addressDTO){
        AddressDTO updatedAddressDTO  = addressService.updateAddress(addressId, addressDTO);
        return new ResponseEntity<>("The Address is Updated successfully", HttpStatus.OK);
    }

    @DeleteMapping("/address/{addressId}" )
    public ResponseEntity<String> deleteAddress(@PathVariable("addressId") Long addressId){
        addressService.deleteAddress(addressId);
        return new ResponseEntity<>("The Address is Deleted successfully", HttpStatus.OK);
    }

}
