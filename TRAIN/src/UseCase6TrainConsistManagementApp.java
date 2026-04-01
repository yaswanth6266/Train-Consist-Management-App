import java.util.*;

public class UseCase6TrainConsistManagementApp {
    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC6 - Map Bogie to Capacity");
        System.out.println("===================================\n");

        // HashMap: bogie -> capacity
        Map<String, Integer> capacityMap = new HashMap<>();

        // Insert values
        capacityMap.put("Sleeper", 72);
        capacityMap.put("AC Chair", 60);
        capacityMap.put("First Class", 40);

        // Display using entrySet
        System.out.println("Bogie Capacity Details:");
        for (Map.Entry<String, Integer> entry : capacityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}