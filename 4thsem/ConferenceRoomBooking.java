import java.util.Scanner;
public class ConferenceRoomBooking {
    public static void main(String[] args) {
        String[][] bookings = new String[5][4]; // [date, start time, end time, name]
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Book a Room\n2. Check Availability\n3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter Date (DD-MM-YYYY): ");
                String date = sc.nextLine();
                System.out.print("Enter Start Time (HH:MM): ");
                String start = sc.nextLine();
                System.out.print("Enter End Time (HH:MM): ");
                String end = sc.nextLine();
                System.out.print("Enter Your Name: ");
                String name = sc.nextLine();

                boolean booked = false;
                for (int i = 0; i < bookings.length; i++) {
                    if (bookings[i][0] == null) {
                        bookings[i][0] = date;
                        bookings[i][1] = start;
                        bookings[i][2] = end;
                        bookings[i][3] = name;
                        booked = true;
                        System.out.println("Room booked successfully!");
                        break;
                    }
                }
                if (!booked) {
                    System.out.println("No available slots.");
                }
            } else if (choice == 2) {
                System.out.print("Enter Date to Check Availability: ");
                String date = sc.nextLine();
                boolean available = true;

                for (String[] booking : bookings) {
                    if (booking[0] != null && booking[0].equals(date)) {
                        available = false;
                        System.out.println("Room is booked from " + booking[1] + " to " + booking[2] + " by " + booking[3]);
                    }
                }
                if (available) {
                    System.out.println("Room is available for the day.");
                }
            } else {
                break;
            }
        }
        sc.close();
    }
}
