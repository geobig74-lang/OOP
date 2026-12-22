package cinema;

public class Ticket implements Payable {
    protected Seat seat;
    protected double price;

    public Ticket(Seat seat, double price) {
        this.seat = seat;
        this.price = price;
    }

    @Override
    public boolean pay() {
        return true;
    }

    public Seat getSeat() { return seat; }
    public double getPrice() { return price; }
}