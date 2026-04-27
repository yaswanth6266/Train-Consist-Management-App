import java.util.*;

public class UseCase20TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===== UC20 - Exception Handling in Search =====");

        try {
            int[] bogieIds = {101, 102, 103};

            // Access invalid index
            System.out.println(bogieIds[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index accessed");

        } finally {
            System.out.println("Search operation completed");
        }
    }
}