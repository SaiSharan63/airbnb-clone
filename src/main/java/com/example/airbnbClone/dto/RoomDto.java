package com.example.airbnbClone.dto;

import com.example.airbnbClone.entity.Hotel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RoomDto {

    private Long id;
    private String type;
    private BigDecimal basePrice;
    private String[] amenities;
    private String[] photos;
    private Integer totalCapacity;
    private Integer count;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
