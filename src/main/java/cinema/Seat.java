package cinema;

public class Seat {
    private int row;
    private int number;
    private boolean isOccupied;

    public Seat(int row, int number) {
        this.row = row;
        this.number = number;
        this.isOccupied = false;
    }

    public void occupy() {
        this.isOccupied = true;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public int getRow() { return row; }
    public int getNumber() { return number; }
}