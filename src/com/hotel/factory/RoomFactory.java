package com.hotel.factory;

import com.hotel.model.Room;

public class RoomFactory {
    public static Room createRoom(String type, int roomNumber) {
        if (type.equalsIgnoreCase("Single")) {
            return new Room(roomNumber, "Single", 1500);
        } 
        else if (type.equalsIgnoreCase("Double")) {
            return new Room(roomNumber, "Double", 2500);
        } 
        else if (type.equalsIgnoreCase("Deluxe")) {
            return new Room(roomNumber, "Deluxe", 4000);
        } 
        else {
            return null;
        }
    }
}