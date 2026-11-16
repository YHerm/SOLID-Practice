package parkinglot;

import coupons.AmountCoupon;
import coupons.PercentCoupon;
import items.BundleItem;
import items.QuantityItem;
import items.WeightItem;

import java.math.BigDecimal;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot(3);

        Ticket ticket1 = parkingLot.enter(1);
        Ticket ticket2 = parkingLot.enter(2);
        Ticket ticket3 = parkingLot.enter(3);
       try {
           Ticket ticket4 = parkingLot.enter(4);
       }
       catch (ParkingLotFull e) {
            System.out.println(e.getMessage());
       }
        try {
            Ticket ticket5 = parkingLot.enter(1);
        }
        catch (ParkingLotFull e) {
            System.out.println(e.getMessage());
        }

        System.out.println(parkingLot.exit(ticket1));
        System.out.println(parkingLot.exit(ticket2));
       parkingLot.exit(new Ticket(LocalTime.now(), 1111));




    }

}
