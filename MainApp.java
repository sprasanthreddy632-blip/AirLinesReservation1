import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== AIRLINE RESERVATION SYSTEM =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    BookTicket.book();
                    break;
                case 2:
                    CancelTicket.cancel();
                    break;
                case 3:
                    System.out.println("Thank You ✈️");
                    System.exit(0);
                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}
