package parkinglot.exceptions;

public class ParkingLotFull extends RuntimeException {

    public ParkingLotFull() {
        super("Parking Lot Full!");
    }

}
