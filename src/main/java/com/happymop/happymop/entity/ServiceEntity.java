package com.happymop.happymop.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "services")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    private String title;
    private String description;
    private Double pricePerUnit;

    @ManyToOne
    @JoinColumn(name = "category_id",nullable = false)
    private ServiceCategory category;
}
