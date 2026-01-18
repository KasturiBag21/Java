import java.util.Scanner;

public class RoomBooking {
    static boolean[] rooms = new boolean[5]; // 5 rooms available

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Book Room\n2. Check Availability\n3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Room Number (0-4): ");
                int room = sc.nextInt();
                if (rooms[room]) {
                    System.out.println("Room already booked!");
                } else {
                    rooms[room] = true;
                    System.out.println("Room booked successfully.");
                }
            } else if (choice == 2) {
                System.out.println("Room Availability:");
                for (int i = 0; i < rooms.length; i++) {
                    System.out.println("Room " + i + ": " + (rooms[i] ? "Booked" : "Available"));
                }
            } else {
                break;
            }
        }
        sc.close();
    }
}
