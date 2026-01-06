import java.util.*;
class StudentMarks {
    public static void main(String[] args) {
        Map<String, List<Integer>> marks = new HashMap<>();

        marks.put("A", Arrays.asList(5, 7, 8));
        marks.put("B", Arrays.asList(8, 3, 9));
        marks.put("C", Arrays.asList(1, 2, 2));
        marks.put("D", Arrays.asList(5, 6, 7));
        marks.put("E", Arrays.asList(7, 9, 6));

        for (String student : marks.keySet()) {
            int total = 0;
            for (int m : marks.get(student)) {
                total += m;
            }
            System.out.println(student + "'s marks = " + total);
        }
    }
}
