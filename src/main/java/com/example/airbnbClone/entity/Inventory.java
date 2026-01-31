package com.example.airbnbClone.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(uniqueConstraints = @UniqueConstraint(
        name = "hotel_room_date",
        columnNames = {"hotel_id","room_id","date"}))

public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="hotel_id")
    private Hotel hotel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "room_id")
    private Room room;

    private LocalDate date;

    private Integer bookedCount;

    private Integer totalCount;
    @Column(nullable = false , precision = 5 , scale = 2)
    private BigDecimal surgeFactor;

    @Column(nullable = false , precision = 10 , scale = 2)
    private BigDecimal price;


    @Column
    private Boolean closed;
    @Column
    private String city;

    @CreationTimestamp
    private LocalDate createdAt;

    @UpdateTimestamp
    private LocalDate updatedAt;
}
