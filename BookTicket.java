import java.util.Scanner;

public class BookTicket {

    public static void book() {

        Scanner sc = new Scanner(System.in);
        ReservationDAO dao = new ReservationDAO();

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Flight No: ");
        String flight = sc.nextLine();

        System.out.print("Enter Source: ");
        String src = sc.nextLine();

        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();

        if (dao.bookTicket(name, flight, src, dest)) {
            System.out.println("✅ Ticket Booked Successfully");
        } else {
            System.out.println("❌ Booking Failed");
        }
    }
}
