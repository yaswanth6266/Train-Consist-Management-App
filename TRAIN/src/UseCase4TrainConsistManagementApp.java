import java.util.*;

public class UseCase4TrainConsistManagementApp {
    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC4 - Maintain Ordered Bogie Consist");
        System.out.println("===================================\n");

        // LinkedList maintains order
        LinkedList<String> trainConsist = new LinkedList<>();

        // Add bogies
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Initial Train: " + trainConsist);

        // Insert at position
        trainConsist.add(2, "Pantry");
        System.out.println("After adding Pantry at position 2: " + trainConsist);

        // Remove first and last
        trainConsist.removeFirst();
        trainConsist.removeLast();

        System.out.println("Final Train Consist: " + trainConsist);
    }
}