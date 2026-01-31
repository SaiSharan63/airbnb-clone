package com.example.airbnbClone.controller;


import com.example.airbnbClone.dto.RoomDto;
import com.example.airbnbClone.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/hotels/{hotelId}/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<RoomDto> createRoom(@RequestBody RoomDto roomDto,@PathVariable Long hotelId){
        return new ResponseEntity<>(roomService.createRoomInHotel(roomDto , hotelId), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable Long hotelId ,@PathVariable Long id){
        return new ResponseEntity<>(roomService.getRoomById(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<RoomDto>> getAllRoomsByHotel(@PathVariable Long hotelId){
        return new ResponseEntity<>(roomService.getAllRooms(hotelId),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRoomById(@PathVariable Long hotelId ,@PathVariable Long id){
        roomService.deleteRoomById(id);
        return new ResponseEntity<>("Room deleted successfully", HttpStatus.OK);
    }

}
