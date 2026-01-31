package com.example.airbnbClone.service;

import com.example.airbnbClone.entity.Room;

public interface InventoryService {

 void initializeRoomForYear(Room room);

 void deleteFutureInventories(Room room);
}
