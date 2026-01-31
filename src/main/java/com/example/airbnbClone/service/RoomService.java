package com.example.airbnbClone.service;

import com.example.airbnbClone.dto.RoomDto;

import java.util.List;

public interface RoomService {

    RoomDto createRoomInHotel(RoomDto roomDto , Long hotelId);

    List<RoomDto> getAllRooms(Long hotelId);

    RoomDto getRoomById(Long roomId);

    void deleteRoomById(Long roomId);
}
