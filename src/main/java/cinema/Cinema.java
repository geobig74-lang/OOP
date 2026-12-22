package cinema;

import java.util.List;

public class Cinema {
    private String name;
    private List<Hall> halls;

    public Cinema(String name, List<Hall> halls) {
        this.name = name;
        this.halls = halls;
    }

    public void addHall(Hall h) {
        halls.add(h);
    }

    public String getName() { return name; }
    public List<Hall> getHalls() { return halls; }
}