import java.util.Scanner;

public class SecondTopper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        System.out.println("Enter number of subjects:");
        int m = sc.nextInt();
        
        sc.nextLine();   // clear buffer

        String[] name = new String[n];
        int[] total = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter student name:");
            name[i] = sc.nextLine();

            System.out.println("Enter marks:");
            for (int j = 0; j < m; j++)
                total[i] += sc.nextInt();

            sc.nextLine(); // clear buffer
        }

        int first = 0, second = 0;
        int firstPos = 0, secondPos = 0;

        for (int i = 0; i < n; i++) {
            if (total[i] > first) {
                second = first;
                secondPos = firstPos;
                first = total[i];
                firstPos = i;
            } else if (total[i] > second) {
                second = total[i];
                secondPos = i;
            }
        }

        System.out.println("Second topper:");
        System.out.println(name[secondPos] + " with marks " + second);

        sc.close();
    }
}
