import java.util.Scanner;

public class CancelTicket {

    public static void cancel() {

        Scanner sc = new Scanner(System.in);
        ReservationDAO dao = new ReservationDAO();

        System.out.print("Enter Passenger Name to Cancel Ticket: ");
        String name = sc.nextLine();

        if (dao.cancelTicket(name)) {
            System.out.println("✅ Ticket Cancelled Successfully");
        } else {
            System.out.println("❌ No Ticket Found");
        }
    }
}
