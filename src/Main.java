import teatre.SeatMapping;
import teatre.customer.Customer;
import teatre.ticket.Ticket;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        final int ROWS = 10;
        final int COLUMNS = 10;
        int id = 1;
        boolean f = false;
        Scanner input = new Scanner(System.in);

        // List of tickets for the current session
        List<Ticket> tickets = new ArrayList<Ticket>();

        // List of customers
        List<Customer> customers = new ArrayList<Customer>();

        SeatMapping seats = new SeatMapping(ROWS,COLUMNS);
        seats.initialize();

        System.out.println("** WELCOME TO ALCALA THEATRE BOOKING TOOL **");
        // Authenticate the user right after starting the app
        authenticate(customers,id);
        while (f != true) {
            System.out.println("-------------------------------------------------");
            System.out.println("You are currently authenticated as --> " + customers.get(id-1).getName().toUpperCase() + " <--");
            System.out.println("Please insert the operation you wish to perform:");
            System.out.println("(1) Booking a seat");
            System.out.println("(2) Printing the current available/reserved seats");
            System.out.println("(3) Printing total amount from the purchased tickets");
            System.out.println("(4) Printing the information from the purchased tickets for a specified row");
            System.out.println("(5) Authenticate with another customer");
            System.out.println("(Other) Exit the application");

            String option = input.next();

            if (option.equals("1")) {
                seats.reserveSeat(tickets, id);
            }
            else if (option.equals("2")) {
                seats.printMap();
            }
            else if (option.equals("3")) {
                totalPrice(tickets, id);
            }
            else if (option.equals("4")) {
                boolean valid_row = false;
                int row = 0;

                System.out.println("-----------------------------------");
                while (!valid_row) {
                    System.out.print("Please enter a valid row number (1-10): ");
                    row = input.nextInt();
                    if (row >= 1 && row <= 10) {
                        valid_row = true;
                    }
                }
                ticketsInfoRow(tickets,row, id);
            }
            else if (option.equals("5")) {
                id++;
                authenticate(customers, id);
            }
            else {
                f = true;
            }
        }
        System.out.println("** THANK YOU FOR USING ALCALA BOOKING TOOL. HAVE A NICE DAY! **");
    }

    public static void totalPrice(List<Ticket> list, int id) {
        double total=0.0;

        for(Ticket t: list){
            if (t.getId() == id) {
                total += t.getPrice();
            }
        }
        System.out.println("The current price for all purchased tickets is: " + total + "€");
    }
    public static void ticketsInfoRow(List<Ticket> list, int row, int id) {
        System.out.println("Listing all purchased tickets for the row: " + row);
        int count = 0;
        for(Ticket t: list){
            if (t.getSeat().getRow() == row && t.getId() == id) {
                count++;
                System.out.println("Seat [" + t.getSeat().getRow() + "][" + t.getSeat().getColumn() + "] --> Purchased date: " +
                        t.getPurchase_date().toString() + ", Show date: " + t.getShow_date().toString() + ", Price: " + t.getPrice()
                        + "€");
            }
        }
        if (count == 0) {
            System.out.println("[Warning] You haven't purchased any tickets in specified row: " + row);
        }
    }

    public static void authenticate(List<Customer> list, int id) {

        int dni;
        String name;
        String surname;
        Scanner input = new Scanner(System.in);

        System.out.println("Please fill the following information to verify your identity: ");
        System.out.println(">> dni (without letter): ");
        dni = input.nextInt();
        System.out.println(">> Name: ");
        name = input.next();
        System.out.println(">> Surname: ");
        surname = input.next();

        list.add(new Customer(id, dni, name, surname));

    }
}