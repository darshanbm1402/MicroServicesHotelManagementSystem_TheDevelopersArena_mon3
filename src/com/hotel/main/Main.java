package com.hotel.main;

import com.hotel.service.HotelService;
import com.hotel.service.impl.HotelServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HotelService service = new HotelServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n======== HOTEL MANAGEMENT SYSTEM ========");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Order Food");
            System.out.println("4. Generate Bill");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> service.showAvailableRooms();
                case 2 -> service.bookRoom();
                case 3 -> service.orderFood();
                case 4 -> service.generateBill();
                case 5 -> service.checkout();
                case 6 -> System.exit(0);
                default -> System.out.println("Invalid!");
            }
        }
    }
}