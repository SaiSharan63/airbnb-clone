package com.example.airbnbClone.service;

import com.example.airbnbClone.dto.HotelDto;
import com.example.airbnbClone.entity.Hotel;
import com.example.airbnbClone.entity.Room;
import com.example.airbnbClone.exception.ResourceNotFoundException;
import com.example.airbnbClone.repository.HotelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;

    @Override
    public HotelDto createHotel(HotelDto hotelDto) {
       log.info("creating new hotel with name :{} ", hotelDto.getName());
       Hotel hotel =modelMapper.map(hotelDto, Hotel.class);
       hotel.setActive(false);
       Hotel hotelEntity = hotelRepository.save(hotel);
       log.info("hotel saved with id :{} ",hotel.getId());
       return modelMapper.map(hotelEntity, HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {

        Hotel hotel =hotelRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Hotel not found with id : "+id));

       return  modelMapper.map(hotel , HotelDto.class);


    }

    @Override
    public HotelDto updateHotel(Long id, HotelDto hotelDto) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id" + id));

        modelMapper.map(hotelDto, hotel);
        Hotel hotelEntity = hotelRepository.save(hotel);
        return modelMapper.map(hotelEntity, HotelDto.class);

    }

    @Override
    @Transactional
    public Boolean deleteHotel(Long id) {
      Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id" + id));
        hotelRepository.deleteById(id);
        for(Room room : hotel.getRooms()){
            inventoryService.deleteFutureInventories(room);
        }
        return true;
    }

    @Override
    public void activateHotel(Long id) {
        log.info("Activating hotel with id: {}",id);

        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id" + id));

        hotel.setActive(true);
        hotelRepository.save(hotel);


    }
}



