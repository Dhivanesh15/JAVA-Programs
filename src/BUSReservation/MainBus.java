package BUSReservation;

import java.util.ArrayList;
import java.util.Scanner;
public class MainBus {
    public static void main(String[] args){

        ArrayList<BUS> buses = new ArrayList<>();
        buses.add(new BUS(1,true,2));

        buses.add(new BUS(2,false,3));

        buses.add(new BUS(3,true,1));

        for(BUS b : buses){
            b.displayBus();
        }

        ArrayList<Booking> book = new ArrayList<>();

        Scanner scan = new Scanner(System.in);
        int user = 1;

        while(user ==1 ) {

            System.out.print("Enter 1 for Booking and 2 for Exit : ");
            user = scan.nextInt();

            if (user == 1) {
                Booking booking = new Booking();
                if (booking.isAvailable(book, buses)) {
                    book.add(booking);
                    System.out.println("Your booking is confirmed..");
                }else {
                    System.out.println("Sorry, bus is fulled .try another bus or date.. ");
                }

            }

        }

    }
}
