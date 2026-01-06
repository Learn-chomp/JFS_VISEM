import java.nio.file.Watchable;
import java.util.ArrayList; //java collection framework package

public class FrequencyCounter {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(); //stores integers in an array
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(10);

        ArrayList<Integer> visited = new ArrayList<>(); //Used to keep track of numbers whose frequency is already counted. 
        for (int i = 0; i < numbers.size(); i++) {
            int current = numbers.get(i);
            if (visited.contains(current)) {
                continue;
            }

            int count = 0;
            for (int j = 0; j < numbers.size(); j++) {
                if (numbers.get(j).equals(current)) {
                    count++;
                }
            }

            visited.add(current);
            System.out.println(current + " -> " + count);
        }
    }
}
