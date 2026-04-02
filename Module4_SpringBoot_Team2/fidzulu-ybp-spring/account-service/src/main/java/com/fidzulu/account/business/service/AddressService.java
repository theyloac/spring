package com.fidzulu.account.business.service;

import com.fidzulu.account.model.Address;

import java.util.List;

public interface AddressService {
    Address findById(int addressID);
    List<Address> findByAccountId(Integer accountId);
    Address addAddress(Address address);
    void updateAddress(Address updatedAddress);
    void deleteAddress(Address address);
}
