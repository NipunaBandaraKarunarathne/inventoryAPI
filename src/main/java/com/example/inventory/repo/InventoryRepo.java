package com.example.inventory.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventory.model.Inventory;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, Integer> {

}
