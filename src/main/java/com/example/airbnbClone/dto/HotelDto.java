package com.example.airbnbClone.dto;

import com.example.airbnbClone.entity.HotelContactInfo;
import com.example.airbnbClone.entity.Room;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
public class HotelDto {

    private Long id;
    private String name;
    private String city;
    private String[] amenities;
    private String[] photos;
    @JsonIgnore
    private Room rooms;
    private HotelContactInfo contactInfo;
    private Boolean active;

}
