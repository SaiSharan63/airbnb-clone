package com.example.airbnbClone.service;

import com.example.airbnbClone.entity.Inventory;
import com.example.airbnbClone.entity.Room;
import com.example.airbnbClone.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@Slf4j
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService{

    private final InventoryRepository inventoryRepository;

    @Override
    public void initializeRoomForYear(Room room) {
        LocalDate today =  LocalDate.now();
        LocalDate endDay = today.plusYears(1);

        for(;!today.isAfter(endDay);today = today.plusDays(1)){
            Inventory inventory = Inventory.builder()
                    .date(today)
                    .hotel(room.getHotel())
                    .bookedCount(0)
                    .surgeFactor(BigDecimal.ONE)
                    .closed(false)
                    .city(room.getHotel().getCity())
                    .price(room.getBasePrice())
                    .room(room)
                    .totalCount(room.getCount())
                    .build();
            inventoryRepository.save(inventory);
        }

    }

    @Override
    public void deleteFutureInventories(Room room) {
        LocalDate today = LocalDate.now();
        inventoryRepository.deleteByDateAfterAndRoom(today  , room);
    }
}
