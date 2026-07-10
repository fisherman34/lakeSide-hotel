package com.dailycodework.lakesidehotel.model;

import java.math.BigDecimal;
import java.util.List;

public class Room {
    private Long id;
    private String roomType;
    private BigDecimal roomPrice;
    private boolean isBooked = false;
    private List<BookedRoom> bookedRooms;

    public Room() {
        
    }
}
