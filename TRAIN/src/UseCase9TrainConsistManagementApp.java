import java.util.*;
import java.util.stream.*;

public class UseCase9TrainConsistManagementApp {

    static class Bogie {
        String type;
        int capacity;

        Bogie(String type, int capacity) {
            this.type = type;
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {

        System.out.println("UC9 - Group Bogies");

        List<Bogie> list = new ArrayList<>();
        list.add(new Bogie("Sleeper", 72));
        list.add(new Bogie("AC Chair", 56));
        list.add(new Bogie("First Class", 24));
        list.add(new Bogie("Sleeper", 70));

        Map<String, List<Bogie>> grouped =
                list.stream().collect(Collectors.groupingBy(b -> b.type));

        grouped.forEach((key, value) -> {
            System.out.println("\nType: " + key);
            value.forEach(b -> System.out.println("Capacity -> " + b.capacity));
        });
    }
}