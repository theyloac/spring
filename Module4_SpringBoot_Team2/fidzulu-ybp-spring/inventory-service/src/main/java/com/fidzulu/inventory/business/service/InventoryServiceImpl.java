package com.fidzulu.inventory.business.service;

import com.fidzulu.inventory.model.Inventory;

import java.util.List;

/**
 * Placeholder implementation of {@link InventoryService}.
 */
public class InventoryServiceImpl implements InventoryService {

    @Override
    public Inventory addInventory(Long productId, int quantity, String location) {
        // TODO: create new Inventory, save using MyBatis mapper, return it
        return null;
    }

    @Override
    public List<Inventory> getInventoryByProductId(Long productId) {
        // TODO: query MyBatis mapper for inventory by productId
        return List.of();
    }

    @Override
    public List<Inventory> getInventoryByLocation(String location) {
        // TODO: query MyBatis mapper for inventory by warehouse location
        return List.of();
    }

    @Override
    public List<Inventory> getAllInventories() {
        // TODO: query MyBatis mapper for all inventories
        return List.of();
    }

    @Override
    public void updateStockQuantity(Inventory inventory, int qty) {
        // TODO: update stock quantity and save using MyBatis mapper
        inventory.setStockQuantity(qty);
    }

    @Override
    public void removeInventory(Long productId, String location) {
        // TODO: delete inventory by productId and warehouse location using MyBatis mapper
    }
}
