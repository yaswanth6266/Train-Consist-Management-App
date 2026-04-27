import java.util.*;

public class UseCase17TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===== UC17 - Sorting Bogie Names =====");

        String[] bogies = {"Sleeper", "AC", "General", "Luxury"};

        Arrays.sort(bogies);

        for (String b : bogies) {
            System.out.println(b);
        }
    }
}