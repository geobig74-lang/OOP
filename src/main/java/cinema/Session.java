package cinema;

import java.util.ArrayList;
import java.util.List;

public class Session {
    private String startTime;
    private Movie movie;
    private List<Ticket> tickets = new ArrayList<>();

    public Session(String startTime, Movie movie) {
        this.startTime = startTime;
        this.movie = movie;
    }

    public Ticket bookSeat(Seat seat, double price, boolean vip) {
        if (seat.isOccupied()) {
            throw new IllegalStateException("Место уже занято");
        }
        seat.occupy();

        Ticket ticket = vip
                ? new VIPTicket(seat, price, 10)
                : new Ticket(seat, price);

        tickets.add(ticket);
        return ticket;
    }

    public String getStartTime() { return startTime; }
    public Movie getMovie() { return movie; }
    public List<Ticket> getTickets() { return tickets; }
}