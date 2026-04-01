import java.util.*;

public class UseCase12TrainConsistManagementApp {

    static class GoodsBogie {
        String type;
        String cargo;

        GoodsBogie(String type, String cargo) {
            this.type = type;
            this.cargo = cargo;
        }
    }

    public static void main(String[] args) {

        System.out.println("UC12 - Safety Compliance Check");

        List<GoodsBogie> list = new ArrayList<>();

        list.add(new GoodsBogie("Cylindrical", "Petroleum"));
        list.add(new GoodsBogie("Rectangular", "Coal"));
        list.add(new GoodsBogie("Cylindrical", "Petroleum"));

        boolean safe = list.stream().allMatch(b ->
                !(b.type.equals("Cylindrical") && !b.cargo.equals("Petroleum"))
        );

        if (safe)
            System.out.println("Train is SAFE");
        else
            System.out.println("Train is NOT SAFE");
    }
}