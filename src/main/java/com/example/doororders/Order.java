package com.example.doororders;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean oneWayDoor;
    private boolean twoWayDoor;

    private Double oneWayWidth;
    private Double oneWayHeight;

    private Double twoWayWidth;
    private Double twoWayHeight;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String phoneNumber;

    private LocalDateTime createdAt;

    private boolean done;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}