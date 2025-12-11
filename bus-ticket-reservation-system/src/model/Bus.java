package model;

public class Bus {
    private int busId;
    private String busName;
    private String fromCity;
    private String toCity;
    private int totalSeats;

    public Bus(int busId, String busName, String fromCity, String toCity, int totalSeats) {
        this.busId = busId;
        this.busName = busName;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.totalSeats = totalSeats;
    }

    public int getBusId() { return busId; }
    public String getBusName() { return busName; }
    public String getFromCity() { return fromCity; }
    public String getToCity() { return toCity; }
    public int getTotalSeats() { return totalSeats; }
}
