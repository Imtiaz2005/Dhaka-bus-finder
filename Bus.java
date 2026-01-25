import java.util.ArrayList;

public class Bus {
    private String name;
    private ArrayList<String> route;
    private boolean ticketAvailable;
    private double ticketPricePerStop; // fare per stop

    public Bus(String name, ArrayList<String> route, boolean ticketAvailable, double ticketPricePerStop) {
        this.name = name;
        this.route = route;
        this.ticketAvailable = ticketAvailable;
        this.ticketPricePerStop = ticketPricePerStop;
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getRoute() {
        return route;
    }

    public boolean isTicketAvailable() {
        return ticketAvailable;
    }

    public double getTicketPricePerStop() {
        return ticketPricePerStop;
    }

    public void setTicketAvailable(boolean available) {
        this.ticketAvailable = available;
    }
}
