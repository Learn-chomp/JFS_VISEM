/*import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FrequencyExample {
    public static void main(String[] args) {

        List<Integer> num_list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();   // n was missing declaration

        for (int i = 0; i < n; i++) {
            System.out.print("Enter data: ");
            int data = sc.nextInt();
            num_list.add(data);
        }

        // Map to store frequency
        Map<Integer, Integer> freqMap = new HashMap<>();

        // Count frequency
        for (Integer num : num_list) {   // for-each loop
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        System.out.println("Key set: " + freqMap.keySet());

        // Print frequencies
        for (Integer k : freqMap.keySet()) {
            System.out.println(k + " --> " + freqMap.get(k));
        }

        sc.close();
    }
}
*/

import java.util.*;
public class FrequencyExample{
    public static void main(String args[]){
        List<Integer> numlst = Arrays.asList(1, 2, 2, 3, 1, 4, 2, 3);
        Set<Integer> unique = new HashSet<>(numlst);

        for(Integer key : unique){
            System.out.println(key + "-->" + Collections.frequency(numlst, key));
        }
    }
}