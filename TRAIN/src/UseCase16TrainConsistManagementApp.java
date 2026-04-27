import java.util.*;

public class UseCase16TrainConsistManagementApp {

    // Bogie class
    static class Bogie {
        String type;
        int capacity;

        Bogie(String type, int capacity) {
            this.type = type;
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== UC16 - Sort Passenger Bogies by Capacity =====");

        // Create bogies
        Bogie[] bogies = {
                new Bogie("Sleeper", 72),
                new Bogie("AC", 50),
                new Bogie("General", 90),
                new Bogie("Luxury", 40)
        };

        // 🔁 Bubble Sort (Ascending by capacity)
        for (int i = 0; i < bogies.length - 1; i++) {
            for (int j = 0; j < bogies.length - i - 1; j++) {

                if (bogies[j].capacity > bogies[j + 1].capacity) {

                    // Swap
                    Bogie temp = bogies[j];
                    bogies[j] = bogies[j + 1];
                    bogies[j + 1] = temp;
                }
            }
        }

        // Display sorted result
        System.out.println("Sorted Bogies (by capacity):");

        for (Bogie b : bogies) {
            System.out.println(b.type + " -> " + b.capacity);
        }
    }
}