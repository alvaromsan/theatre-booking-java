package teatre.seat;

public class Seat {

    char status;
    int row, column;

    public Seat(char status, int row, int column) {
        this.status = status;
        this.row = row;
        this.column = column;
    }

    public char getStatus() {
        return status;
    }

    public void setStatus(char status) {
        this.status = status;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public Seat(char status) {
        this.status = status;
    }
}
