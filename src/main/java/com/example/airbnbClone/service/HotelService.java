package com.example.airbnbClone.service;

import com.example.airbnbClone.dto.HotelDto;
import com.example.airbnbClone.entity.Hotel;

public interface HotelService {

    HotelDto createHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotel(Long id , HotelDto hotelDto);

    Boolean deleteHotel(Long id);

    void activateHotel(Long id);
}
