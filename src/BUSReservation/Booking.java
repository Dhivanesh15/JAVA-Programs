package BUSReservation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Scanner;

public class Booking {
     String name;
     int busNo;
    Date date;

    public Booking(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Passenger Name : ");
        name = scan.next();
        System.out.println("Enter the bus no : " );
        busNo = scan.nextInt();
        System.out.println("Enter in format of dd-MM-yyyy");
        String dataFormat = scan.next();
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
        try {
         date = format.parse(dataFormat);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isAvailable(ArrayList<Booking> book,ArrayList<BUS> buses){
        int capacity = 0;
        for (BUS bus : buses){
            if(bus.getBusNo() == busNo)
                capacity = bus.getCapacity();
        }
        int booked = 0;
        for (Booking b : book){
            if(b.busNo == busNo && b.date.equals(date))
                booked++;
        }
        return booked < capacity;
    }
}
