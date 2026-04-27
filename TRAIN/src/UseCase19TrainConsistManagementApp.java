import java.util.*;

public class UseCase19TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===== UC19 - Binary Search =====");

        int[] bogieIds = {101, 102, 103, 104, 105};

        int key = 104;

        int index = Arrays.binarySearch(bogieIds, key);

        if (index >= 0) {
            System.out.println("Found at position: " + index);
        } else {
            System.out.println("Not Found");
        }
    }
}