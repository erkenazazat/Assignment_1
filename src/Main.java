public class Main {
    public static void main(String[] args) {

        // Create Bus objects
        Bus bus1 = new Bus(10, 50, "City Center");
        Bus bus2 = new Bus(20, 40, "University");

        // Create Commuter objects
        Commuter commuter1 = new Commuter("Alem", 17);
        Commuter commuter2 = new Commuter("Yerkenaz", 20);

        // Create TransportService object
        TransportService service = new TransportService("City Public Transport");

        // Display info
        bus1.displayInfo();
        bus2.displayInfo();

        commuter1.displayInfo();
        commuter2.displayInfo();

        service.displayInfo();

        // Compare buses
        if (bus1.getCapacity() > bus2.getCapacity()) {
            System.out.println("Bus 1 has bigger capacity than Bus 2");
        } else if (bus1.getCapacity() < bus2.getCapacity()) {
            System.out.println("Bus 2 has bigger capacity than Bus 1");
        } else {
            System.out.println("Both buses have equal capacity");
        }
    }
}
