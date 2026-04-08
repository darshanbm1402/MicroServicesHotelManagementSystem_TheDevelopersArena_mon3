package com.hotel.service.impl;

import com.hotel.model.*;
import com.hotel.service.HotelService;
import com.hotel.factory.RoomFactory;
import com.hotel.strategy.*;
import com.hotel.util.Logger;

import java.util.*;

public class HotelServiceImpl implements HotelService {
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private Logger logger = Logger.getInstance();

    public HotelServiceImpl() {
        for (int floor = 1; floor <= 3; floor++) {
            for (int i = 1; i <= 5; i++)
                rooms.add(RoomFactory.createRoom("Single", floor * 100 + i));
            for (int i = 6; i <= 10; i++)
                rooms.add(RoomFactory.createRoom("Double", floor * 100 + i));
            for (int i = 11; i <= 15; i++)
                rooms.add(RoomFactory.createRoom("Deluxe", floor * 100 + i));
        }
    }

    @Override
    public void showAvailableRooms() {
        System.out.println("\n======= AVAILABLE ROOMS =======");
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r.getRoomNumber() + " | " + r.getRoomType() + " | Rs." + r.getPrice());
            }
        }
    }

    @Override
    public void bookRoom() {
        System.out.println("\n======= ROOM BOOKING =======");
        System.out.println("1. Single\n2. Double\n3. Deluxe");
        int typeChoice = sc.nextInt();
        String type = (typeChoice == 1) ? "Single" :
                      (typeChoice == 2) ? "Double" :
                      (typeChoice == 3) ? "Deluxe" : "";
        if (type.isEmpty()) {
            System.out.println("Invalid choice!");
            return;
        }
        
        System.out.print("Enter number of rooms: ");
        int requiredRooms = sc.nextInt();
        System.out.println("Preferred Floor? 1.First 2.Second 3.Third 4.Any");
        int floorChoice = sc.nextInt();
        System.out.print("Enter number of days: ");
        int days = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        List<Room> selectedRooms = new ArrayList<>();

        for (Room room : rooms) {
            int floor = room.getRoomNumber() / 100;
            boolean floorMatch =
                    (floorChoice == 4) ||
                    (floorChoice == 1 && floor == 1) ||
                    (floorChoice == 2 && floor == 2) ||
                    (floorChoice == 3 && floor == 3);
            if (room.getRoomType().equalsIgnoreCase(type) && room.isAvailable() && floorMatch) {
                selectedRooms.add(room);
                if (selectedRooms.size() == requiredRooms) break;
            }
        }
        if (selectedRooms.size() < requiredRooms) {
            System.out.println("Rooms not available!");
            return;
        }

        System.out.print("Rooms Available: ");
        for (Room r : selectedRooms) System.out.print(r.getRoomNumber() + " ");
        System.out.print("\nConfirm booking (yes/no): ");
        String confirm = sc.nextLine();

        if (!confirm.equalsIgnoreCase("yes")) return;
        Customer customer = new Customer(new Random().nextInt(1000), name, phone);
        Booking booking = new Booking(customer, selectedRooms, days, "ROOM");
        bookings.add(booking);
        for (Room r : selectedRooms) r.setAvailable(false);
        double total = booking.calculateTotalBill();
        System.out.println("\n===== BOOKING CONFIRMED =====");
        System.out.println("Customer Name : " + name);
        System.out.print("Rooms         : ");
        for (Room r : selectedRooms) System.out.print(r.getRoomNumber() + " ");
        System.out.println("\nTotal Amount  : Rs." + total);
    }

    @Override
    public void orderFood() {
        sc.nextLine(); 
        System.out.println("\n1. Existing Customer\n2. New Food Order");
        int choice = sc.nextInt();
        sc.nextLine(); 
        Booking booking = null;
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        for (Booking b : bookings) {
            if (b.getCustomer().getName().equalsIgnoreCase(name)) {
                booking = b;
                break;
            }
        }

        // If NOT found → create new FOOD booking
        if (booking == null) {
            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();
            Customer c = new Customer(new Random().nextInt(1000), name, phone);
            booking = new Booking(c, new ArrayList<>(), 0, "FOOD");
            bookings.add(booking);
        }
        if (booking == null) {
            System.out.println("Customer not found!");
            return;
        }
        while (true) {
            System.out.println("1.Breakfast 2.Lunch 3.Dinner 4.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                booking.addFoodBill(200);
//                booking.setBookingType("BOTH");
            }
            else if (ch == 2) {
                booking.addFoodBill(500);
//                booking.setBookingType("BOTH");
            }
            else if (ch == 3) {
                booking.addFoodBill(700);
//                booking.setBookingType("BOTH");
            }
            else {
                break;
            }
        }
    }

    @Override
    public void generateBill() {
        sc.nextLine(); 
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        Booking booking = null;
        for (Booking b : bookings) {
            if (b.getCustomer().getName().equalsIgnoreCase(name)) {
                booking = b;
                break;
            }
        }
        if (booking == null) {
            System.out.println("Customer not found!");
            return;
        }
        double total = booking.calculateTotalBill();
        System.out.println("\n------- BILL -------");
        System.out.println("Name: " + booking.getCustomer().getName());
     
        String type;
        boolean hasRooms = !booking.getRooms().isEmpty();
        boolean hasFood = booking.getFoodBill() > 0;
        if (hasRooms && hasFood) {
            type = "BOTH";
        } else if (hasRooms) {
            type = "ROOM";
        } else {
            type = "FOOD";
        }
        System.out.println("Type: " + type);

        if (!booking.getRooms().isEmpty()) {
            System.out.print("Rooms: ");
            for (Room r : booking.getRooms())
                System.out.print(r.getRoomNumber() + " ");
            System.out.println("\nDays: " + booking.getDays());
        }
        System.out.println("Food: Rs." + booking.getFoodBill());
        System.out.println("Total: Rs." + total);
        
        System.out.println("1.Cash 2.Card 3.UPI");
        int ch = sc.nextInt();
        PaymentStrategy p = null;
        if (ch == 1) p = new CashPayment();
        else if (ch == 2) p = new CardPayment();
        else if (ch == 3) p = new UpiPayment();
        if (p != null) p.pay(total);
    }

    @Override
    public void checkout() {
        sc.nextLine(); 
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        Booking booking = null;
        for (Booking b : bookings) {
            if (b.getCustomer().getName().equalsIgnoreCase(name)) {
                booking = b;
                break;
            }
        }
        if (booking == null) {
            System.out.println("Customer not found!");
            return;
        }
        for (Room r : booking.getRooms()) {
            r.setAvailable(true);
        }
        bookings.remove(booking);
        System.out.println("Checkout successful!");
    }
}