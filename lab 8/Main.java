class BusReservation {

    int seats = 1;

    synchronized void bookSeat(String name) {

        if (seats > 0) {
            System.out.println(name + " is booking the seat");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " booked successfully");
        } else {
            System.out.println(name + " failed! No seats available");
        }
    }
}

class Customer extends Thread {

    BusReservation bus;

    Customer(BusReservation bus, String name) {
        super(name);
        this.bus = bus;
    }

    public void run() {
        bus.bookSeat(getName());
    }
}

public class Main {

    public static void main(String[] args) {

        BusReservation bus = new BusReservation();

        Customer c1 = new Customer(bus, "Customer 1");
        Customer c2 = new Customer(bus, "Customer 2");

        c1.start();
        c2.start();
    }
}

