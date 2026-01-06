import java.util.*;

class ReverseSet {
    public static void main(String[] args) {

        Set<Integer> set = new LinkedHashSet<>(Arrays.asList(10, 20, 30, 40, 50));
        List<Integer> list = new ArrayList<>(set);

        Collections.reverse(list);

        System.out.println("Reverse List:" + list);
    }
}
