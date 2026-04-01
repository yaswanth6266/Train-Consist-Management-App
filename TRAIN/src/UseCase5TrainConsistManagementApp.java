import java.util.*;

public class UseCase5TrainConsistManagementApp {
    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC5 - Preserve Insertion Order of Bogies");
        System.out.println("===================================\n");

        // LinkedHashSet maintains order + no duplicates
        Set<String> formation = new LinkedHashSet<>();

        // Add bogies
        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");

        // Add duplicate
        formation.add("Sleeper");

        // Display
        System.out.println("Final Train Formation:");
        System.out.println(formation);

        System.out.println("\nNote: Duplicates are removed automatically.");
    }
}