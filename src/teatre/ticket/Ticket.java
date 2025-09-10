package teatre.ticket;

import teatre.seat.Seat;
import java.util.Date;

public class Ticket {
    int id; // customer identifier
    Seat seat;
    Date purchase_date;
    Date show_date;
    double price;


    public Ticket(int id, Seat seat, Date purchase_date, Date show_date, double price) {
        this.id = id;
        this.seat = seat;
        this.purchase_date = purchase_date;
        this.show_date = show_date;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public Date getPurchase_date() {
        return purchase_date;
    }

    public void setPurchase_date(Date purchase_date) {
        this.purchase_date = purchase_date;
    }

    public Date getShow_date() {
        return show_date;
    }

    public void setShow_date(Date show_date) {
        this.show_date = show_date;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
