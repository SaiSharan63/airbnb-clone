package com.example.airbnbClone.repository;

import com.example.airbnbClone.entity.Inventory;
import com.example.airbnbClone.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    void deleteByDateAfterAndRoom(LocalDate date , Room room);
}
