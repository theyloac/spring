package com.fidzulu.account.business.service;

import com.fidzulu.account.model.Region;

import java.util.Collections;
import java.util.List;

public class RegionServiceImpl implements RegionService {

    @Override
    public Region findById(int regionID) {
        return null;
    }

    @Override
    public List<Region> findByName(String regionName) {
        return Collections.emptyList();
    }

    @Override
    public Region addRegion(Region region) {
        return null;
    }

    @Override
    public void updateRegion(Region updatedRegion) {
        // TODO: validate and update
    }

    @Override
    public void deleteRegion(Region region) {
        // TODO: check integrity, delete
    }
}
