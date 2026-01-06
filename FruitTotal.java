import java.util.*;

class FruitTotal {
    public static void main(String[] args) {

        Map<Character, Integer> map = new HashMap<>();
        map.put('A', 10);
        map.put('B', 5);
        map.put('C', 3);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter fruits: ");
        String s = sc.next();

        int sum = 0;
        for (int i = 0; i < s.length(); i++)
            sum += map.get(s.charAt(i));

        System.out.println("The total Price is: " + sum);
        sc.close();
    }
}
