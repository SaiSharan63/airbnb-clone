package com.example.airbnbClone.controller;

import com.example.airbnbClone.dto.HotelDto;
import com.example.airbnbClone.entity.Hotel;
import com.example.airbnbClone.service.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/hotels")
@Slf4j
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @PostMapping
    public ResponseEntity<HotelDto> createHotel(@RequestBody HotelDto hotelDto){
        return new ResponseEntity<>(hotelService.createHotel(hotelDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelDto> getHotelById(@PathVariable Long id){
        return new ResponseEntity<>(hotelService.getHotelById(id),HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<HotelDto> updateHotel(@PathVariable Long id,
                                                @RequestBody HotelDto hotelDto){
        return new ResponseEntity<>(hotelService.updateHotel(id, hotelDto), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteHotel(@PathVariable Long id){
        return new ResponseEntity<>(hotelService.deleteHotel(id),HttpStatus.OK);
    }

    @PatchMapping("/activate/{id}")
    public ResponseEntity<String> activateHotel(@PathVariable Long id){
        hotelService.activateHotel(id);
        return new ResponseEntity<>("Hotel Activated atuucessfully", HttpStatus.OK);
    }

}
