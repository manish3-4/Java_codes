import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class collectionAndGenericsExample {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int j = 0; j < 10; j++) {
            list.add(j);
        }

        System.out.println(list);
        for (Integer integer : list) {
            System.out.print(integer);
        }

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Manish");
        map.putAll();

    }
}
