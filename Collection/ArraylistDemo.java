import java.util.*;

public class ArraylistDemo {
    public static void main(String[] args) {

        ArrayList<Integer> lt1 = new ArrayList<>();
        ArrayList<Integer> lt2 = new ArrayList<>(List.of(40, 50, 60, 70, 80, 90));

        lt1.add(10);
        lt1.add(0, 20);
        lt1.addAll(1, lt2);

        System.out.println(lt1);
    }
}
