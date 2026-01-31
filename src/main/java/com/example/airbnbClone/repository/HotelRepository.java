package com.example.airbnbClone.repository;


import com.example.airbnbClone.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
