import java.util.Scanner;

public class Train {

    String[] username = { "Bob", "Alice", "Charlie", "David", "Eve", "Frank", "Waleed" };
    int[] password = { 1234, 5678, 9012, 3456, 7890, 2345, 6767 };

    String[] train = { "Express", "Local", "Intercity" };
    String[][] seats = {
            { "A1", "A2", "A3" },
            { "B1", "B2" },
            { "C1", "C2", "C3" }
    };

    boolean loggedIn = false;

    void login(String inputUser, int inputPassword) {

        for (int i = 0; i < username.length; i++) {
            if (username[i].equals(inputUser) && password[i] == inputPassword) {
                loggedIn = true;
                break;
            }
        }

        if (loggedIn) {
            System.out.println("User already logged in");
        } else {
            System.out.println("User is not logged in x(");
            System.exit(0);
        }

    }

    void book(String inputTrain, String inputSeat) {
        boolean found = false;

        for (int i = 0; i < train.length; i++) {
            if (train[i].equals(inputTrain)) {
                for (int j = 0; j < seats[i].length; j++) {
                    if (seats[i][j].equals(inputSeat)) {
                        found = true;
                        break;
                    }
                }
            }
        }
        if (found) {
            System.out.println("Train and seat booked successfully!");
        } else {
            System.out.println("We are sorry! No seats available :(");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Train t = new Train();
        System.out.println("Log in to book a train ticket");

        System.out.println("Enter username:");
        String user = sc.nextLine();
        System.out.println("Enter password:");
        int pass = sc.nextInt();
        sc.nextLine();
        t.login(user, pass);

        System.out.println("Available trains:");
        for (int i = 0; i < t.train.length; i++) {
            System.out.println("- " + t.train[i]);
        }
        System.out.println();

        System.out.println("Select your train: ");
        String trainName = sc.nextLine();
        System.out.println();

        int index = -1;

        for (int i = 0; i < t.train.length; i++) {
            if (t.train[i].equals(trainName)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Available seats:");

            for (int j = 0; j < t.seats[index].length; j++) {
                System.out.print(t.seats[index][j] + " ");
            }

            System.out.println();
        }
        System.out.println("Select your seat: ");
        String seat = sc.nextLine();
        t.book(trainName, seat);
    }

}
