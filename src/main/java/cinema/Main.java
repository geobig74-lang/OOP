package cinema;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Hall hall = new Hall(1);
        Seat seat = new Seat(5, 12);
        hall.addSeat(seat);

        Cinema cinema = new Cinema("Киномакс", new ArrayList<>(List.of(hall)));

        Movie movie = new Movie("Дюна", 155);
        Session session = new Session("18:00", movie);

        Ticket ticket = session.bookSeat(seat, 700.0, true);

        System.out.println("Кинотеатр: " + cinema.getName());
        System.out.println("Фильм: " + session.getMovie().getTitle());
        System.out.println("Место: ряд " + seat.getRow() + ", место " + seat.getNumber());
        System.out.println("Цена билета: " + ticket.getPrice());
        System.out.println("Оплачен: " + ticket.pay());
    }
}