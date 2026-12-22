package cinema;

public class VIPTicket extends Ticket {
    private int vipBonus;

    public VIPTicket(Seat seat, double price, int vipBonus) {
        super(seat, price);
        this.vipBonus = vipBonus;
    }

    public int getVipBonus() { return vipBonus; }
}