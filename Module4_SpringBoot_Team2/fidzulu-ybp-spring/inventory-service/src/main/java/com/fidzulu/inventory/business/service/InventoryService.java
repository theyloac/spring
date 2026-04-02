package com.fidzulu.inventory.business.service;

import com.fidzulu.inventory.model.Inventory;

import java.util.List;

/**
 * Service contract for Inventory operations.
 * References products by ID only (cross-service boundary).
 */
public interface InventoryService {

    Inventory addInventory(Long productId, int quantity, String location);

    List<Inventory> getInventoryByProductId(Long productId);

    List<Inventory> getInventoryByLocation(String location);

    List<Inventory> getAllInventories();

    void updateStockQuantity(Inventory inventory, int qty);

    void removeInventory(Long productId, String location);
}
