package com.happymop.happymop.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "provider_id",nullable = false)
    private Provider provider;

    @ManyToOne
    @JoinColumn(name = "service_id",nullable = false)
    private ServiceEntity service;

    private LocalDateTime bookingDatetime;
    private Integer duration;
    private String status;   // PENDING / ACCEPTED / COMPLETED
}
