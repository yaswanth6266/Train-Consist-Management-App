import java.util.*;

public class UseCase15TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===== UC15 - Safe Cargo Assignment =====");

        try {
            int capacity = 100;
            int load = 120;

            if (load > capacity) {
                throw new Exception("Overload! Capacity exceeded");
            }

            System.out.println("Cargo assigned successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Operation Completed (finally block executed)");
        }
    }
}