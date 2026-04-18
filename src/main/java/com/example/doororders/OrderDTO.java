package com.example.doororders;

import lombok.Data;

@Data
public class OrderDTO {
    private boolean oneWayDoor;
    private boolean twoWayDoor;

    private Double oneWayWidth;
    private Double oneWayHeight;

    private Double twoWayWidth;
    private Double twoWayHeight;

    private String description;
    private String phoneNumber;
    private boolean done;
}