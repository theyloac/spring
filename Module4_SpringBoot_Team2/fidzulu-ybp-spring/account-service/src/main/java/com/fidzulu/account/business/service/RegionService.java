package com.fidzulu.account.business.service;

import com.fidzulu.account.model.Region;

import java.util.List;

public interface RegionService {
    Region findById(int regionID);
    List<Region> findByName(String regionName);
    Region addRegion(Region region);
    void updateRegion(Region updatedRegion);
    void deleteRegion(Region region);
}
