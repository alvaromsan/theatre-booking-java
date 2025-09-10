package teatre;


import teatre.seat.Seat;
import teatre.ticket.Ticket;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class SeatMapping {

    Seat seats[][];

    public SeatMapping (int rows, int columns) {
        this.seats = new Seat[rows][columns];
    }

    public void initialize () {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length ; j++) {
                seats[i][j] = new Seat('L');;
            }
        }
    }
    public void printMap () {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length ; j++) {
                System.out.print(seats[i][j].getStatus());
            }
            System.out.println();
        }
    }

    public void reserveSeat (List<Ticket> tickets, int id) {
        Scanner input = new Scanner(System.in);
        int row,column;
        row=column=0;
        boolean valid_row, valid_column, f;
        valid_row=valid_column=f = false;

        while (f != true) {
            valid_row = valid_column = false;
            System.out.println("-- Please enter a valid seat number --");
            while (valid_row == false) {
                System.out.print("Row number (1-10): ");
                row = input.nextInt();
                if (row >= 1 && row <= 10) {
                    valid_row = true;
                }
            }

            while (valid_column == false) {
                System.out.print("Column number (1-10): ");
                column = input.nextInt();
                if (column >= 1 && column <= 10) {
                    valid_column = true;
                }
            }

            if (seats[row - 1][column - 1].getStatus() == 'L') {
                seats[row - 1][column - 1].setStatus('X');
                tickets.add(new Ticket(id, new Seat('L', row, column), new Date(), new Date(), 6.5));
                System.out.println("** The seat [" + row + "][" + column + "] has been successfully booked **");
            } else {
                System.out.println("[Error] The seat [" + row + "][" + column + "] is already taken. Your operation was cancelled");
            }

            System.out.print("Would you like you book another seat? (Y) Yes | (N) No: ");

            String option = input.next();

            if (option.equalsIgnoreCase("n") || option.equalsIgnoreCase("no")) {
                f = true;
            }
        }
    }
}
