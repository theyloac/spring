package com.fidzulu.account.business.service;

import com.fidzulu.account.model.Address;

import java.util.Collections;
import java.util.List;

public class AddressServiceImpl implements AddressService {

    @Override
    public Address findById(int addressID) {
        return null;
    }

    @Override
    public List<Address> findByAccountId(Integer accountId) {
        return Collections.emptyList();
    }

    @Override
    public Address addAddress(Address address) {
        // TODO: validate, persist, create audit record
        return null;
    }

    @Override
    public void updateAddress(Address updatedAddress) {
        // TODO: fetch old, create audit, update, persist
    }

    @Override
    public void deleteAddress(Address address) {
        // TODO: create audit, soft-delete, persist
    }
}
