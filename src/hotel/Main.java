package hotel;

import hotel.auth.AuthService;
import hotel.exception.HotelException;
import hotel.exception.InvalidLoginException;
import hotel.manager.GuestManager;
import hotel.manager.RequestManager;
import hotel.manager.RoomManager;
import hotel.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final AuthService auth = new AuthService();
    private static final GuestManager guests = new GuestManager(auth);
    private static final RoomManager rooms = new RoomManager(auth);
    private static final RequestManager requests = new RequestManager(auth);
    private static final List<Staff> staffList = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== Hotel Room Service System ===");
        while (true) {
            if (!loginScreen()) return;
            seedData();
            runMenu();
            auth.logout();
            System.out.println("Logged out.");
            System.out.print("Login again? (y/n): ");
            if (!in.nextLine().trim().equalsIgnoreCase("y")) return;
        }
    }

    private static boolean loginScreen() {
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Username: ");
            String u = in.nextLine().trim();
            System.out.print("Password: ");
            String p = in.nextLine().trim();
            try {
                auth.login(u, p);
                System.out.println("Welcome, " + auth.getCurrentUser().getUsername() + "!");
                return true;
            } catch (InvalidLoginException e) {
                System.out.println(e.getMessage() + " (attempt " + attempt + "/3)");
            }
        }
        System.out.println("Too many failed attempts. Exiting.");
        return false;
    }

    private static void seedData() {
        if (!staffList.isEmpty()) return;
        try {
            rooms.add(new StandardRoom(101, 50));
            rooms.add(new DeluxeRoom(201, 90));
            rooms.add(new Suite(301, 150));
        } catch (HotelException e) {
            System.out.println(e.getMessage());
        }
        staffList.add(new Staff(1, "Ahmed", "0100000001", "Waiter"));
        staffList.add(new Staff(2, "Sara", "0100000002", "Housekeeper"));
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1) Add guest         2) View guests      3) Search guest");
        System.out.println("4) Update guest      5) Delete guest");
        System.out.println("6) Add room          7) View rooms       8) Update room price   9) Delete room");
        System.out.println("10) Check-in");
        System.out.println("11) New service request   12) View requests");
        System.out.println("13) Assign staff     14) Mark request done   15) Delete request");
        System.out.println("16) Bill & Check-out");
        System.out.println("0) Logout");
        System.out.print("Choice: ");
    }

    private static void runMenu() {
        while (true) {
            printMenu();
            int choice = readInt("");
            if (choice == 0) return;
            try {
                handle(choice);
            } catch (HotelException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Invalid operation: " + e.getMessage());
            }
        }
    }

    private static void handle(int choice) throws HotelException {
        switch (choice) {
            case 1:
                Guest g = guests.add(readLine("Name: "), readLine("Phone: "));
                System.out.println("Added: " + g);
                break;
            case 2:
                printList(guests.getAll());
                break;
            case 3:
                printList(guests.searchByName(readLine("Search name: ")));
                break;
            case 4:
                guests.update(readInt("Guest ID: "), readLine("New name: "), readLine("New phone: "));
                System.out.println("Guest updated.");
                break;
            case 5:
                guests.delete(readInt("Guest ID: "));
                System.out.println("Guest deleted.");
                break;
            case 6:
                addRoom();
                break;
            case 7:
                printList(rooms.getAll());
                break;
            case 8:
                rooms.updatePrice(readInt("Room number: "), readDouble("New price: "));
                System.out.println("Price updated.");
                break;
            case 9:
                rooms.delete(readInt("Room number: "));
                System.out.println("Room deleted.");
                break;
            case 10:
                Guest gi = guests.get(readInt("Guest ID: "));
                rooms.checkIn(readInt("Room number: "), gi, readInt("Nights: "));
                System.out.println("Check-in done: " + gi);
                break;
            case 11:
                newRequest();
                break;
            case 12:
                printList(requests.getAll());
                break;
            case 13:
                int reqId = readInt("Request ID: ");
                for (Staff s : staffList) System.out.println(s.getId() + ") " + s.getName() + " - " + s.getPosition());
                int staffId = readInt("Staff ID: ");
                requests.assignStaff(reqId, findStaff(staffId));
                System.out.println("Staff assigned.");
                break;
            case 14:
                requests.markDone(readInt("Request ID: "));
                System.out.println("Marked as DONE.");
                break;
            case 15:
                requests.delete(readInt("Request ID: "));
                System.out.println("Request deleted.");
                break;
            case 16:
                billAndCheckOut();
                break;
            default:
                System.out.println("Unknown choice.");
        }
    }

    private static void addRoom() throws HotelException {
        int number = readInt("Room number: ");
        double price = readDouble("Price per night: ");
        int type = readInt("Type (1=Standard, 2=Deluxe, 3=Suite): ");
        Room room;
        if (type == 1) room = new StandardRoom(number, price);
        else if (type == 2) room = new DeluxeRoom(number, price);
        else if (type == 3) room = new Suite(number, price);
        else throw new IllegalArgumentException("Unknown room type");
        rooms.add(room);
        System.out.println("Added: " + room);
    }

    private static void newRequest() throws HotelException {
        Guest guest = guests.get(readInt("Guest ID: "));
        int type = readInt("Service (1=Food, 2=Laundry, 3=Cleaning): ");
        ServiceItem service;
        if (type == 1) {
            service = new FoodService(readLine("Item name: "), readDouble("Unit price: "), readInt("Quantity: "));
        } else if (type == 2) {
            service = new LaundryService(readInt("Pieces: "));
        } else if (type == 3) {
            service = new CleaningService();
        } else {
            throw new IllegalArgumentException("Unknown service type");
        }
        System.out.println("Created: " + requests.create(guest, service));
    }

    private static void billAndCheckOut() throws HotelException {
        Guest guest = guests.get(readInt("Guest ID: "));
        if (!guest.isCheckedIn()) throw new IllegalStateException("Guest is not checked in");
        Room room = rooms.find(guest.getRoomNumber());
        Bill bill = new Bill(guest, room, guest.getNights());
        for (Request r : requests.getByGuest(guest)) {
            bill.addItem(r.getService());
        }
        bill.print();
        rooms.checkOut(guest);
        System.out.println("Guest checked out. Room " + room.getRoomNumber() + " is available again.");
    }

    private static Staff findStaff(int id) throws HotelException {
        for (Staff s : staffList) {
            if (s.getId() == id) return s;
        }
        throw new hotel.exception.RecordNotFoundException("Staff " + id + " not found");
    }

    private static <T> void printList(List<T> list) {
        if (list.isEmpty()) System.out.println("(nothing to show)");
        for (T item : list) System.out.println(item);
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number. ");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number. ");
            }
        }
    }
}