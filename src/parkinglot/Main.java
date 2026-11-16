package parkinglot;

import parkinglot.exceptions.ParkingLotFull;

import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot(3);

        Ticket ticket1 = parkingLot.enter("1");
        Ticket ticket2 = parkingLot.enter("2");
        try {
           Ticket basicTicket4 = parkingLot.enter("4");
       }
       catch (ParkingLotFull e) {
            System.out.println(e.getMessage());
       }
        try {
            Ticket basicTicket5 = parkingLot.enter("1");
        }
        catch (ParkingLotFull e) {
            System.out.println(e.getMessage());
        }

        System.out.println(parkingLot.exit(ticket1));
        System.out.println(parkingLot.exit(ticket2));
        parkingLot.exit(new Ticket("1111", LocalTime.now()));
    }

}
