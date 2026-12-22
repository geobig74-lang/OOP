package cinema;

import java.util.ArrayList;
import java.util.List;

public class Hall {
    private int number;
    private List<Seat> seats = new ArrayList<>();

    public Hall(int number) {
        this.number = number;
    }

    public void addSeat(Seat s) {
        seats.add(s);
    }

    public List<Seat> getSeats() {
        return seats;
    }
}