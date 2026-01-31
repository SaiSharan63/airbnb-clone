package com.example.airbnbClone.service;


import com.example.airbnbClone.dto.HotelDto;
import com.example.airbnbClone.dto.RoomDto;
import com.example.airbnbClone.entity.Hotel;
import com.example.airbnbClone.entity.Room;
import com.example.airbnbClone.exception.ResourceNotFoundException;
import com.example.airbnbClone.repository.HotelRepository;
import com.example.airbnbClone.repository.InventoryRepository;
import com.example.airbnbClone.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService{

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;


    @Override
    @Transactional
    public RoomDto createRoomInHotel(RoomDto roomDto, Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not found with id :"+hotelId));
         log.info("creating new room in hotel :{} ",hotelId);
        Room room = modelMapper.map(roomDto , Room.class);
        room.setHotel(hotel);
        room = roomRepository.save(room);
        // creating inventory for the room
        inventoryService.initializeRoomForYear(room);
        return modelMapper.map(room , RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRooms(Long hotelId) {
        log.info("fetching all rooms ");
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not found with id :"+hotelId));

        List<Room> rooms = hotel.getRooms();
        return rooms.stream()
                .map(room-> modelMapper.map(room , RoomDto.class))
                .collect(Collectors.toList());

    }

    @Override
    public RoomDto getRoomById(Long roomId) {

        log.info("Fetching rom with id: {} ",roomId);
        Room room = roomRepository.findById(roomId)
                .orElseThrow(()-> new ResourceNotFoundException("Room not found with id :"+roomId));
        return modelMapper.map(room , RoomDto.class);

    }

    @Override
    @Transactional
    public void deleteRoomById(Long roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(()-> new ResourceNotFoundException("Room not found with id :"+roomId));
        log.info("Deleting room with id :{} ",roomId);
        inventoryService.deleteFutureInventories(room);
        roomRepository.deleteById(roomId);




    }
}
