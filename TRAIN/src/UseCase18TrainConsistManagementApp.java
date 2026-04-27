
import java.util.*;

public class UseCase18TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===== UC18 - Linear Search =====");

        int[] bogieIds = {101, 102, 103, 104, 105};
        int key = 103;
        boolean found = false;

        for (int i = 0; i < bogieIds.length; i++) {
            if (bogieIds[i] == key) {
                System.out.println("Found at position: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Not Found");
        }
    }
}