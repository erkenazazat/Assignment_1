public class Bus {
    private int busNumber;
    private int capacity;
    private String route;

    // Constructor
    public Bus(int busNumber, int capacity, String route) {
        this.busNumber = busNumber;
        this.capacity = capacity;
        this.route = route;
    }

    // Getters & Setters
    public int getBusNumber() { return busNumber; }
    public void setBusNumber(int busNumber) { this.busNumber = busNumber; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    // Method to display info
    public void displayInfo() {
        System.out.println("Bus number: " + busNumber + ", Capacity: " + capacity + ", Route: " + route);
    }
}
