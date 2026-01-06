import java.util.Scanner;

public class SecondTopperUsingZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        System.out.println("Enter number of subjects:");
        int m = sc.nextInt();
        sc.nextLine(); // clear buffer

        String[] name = new String[n];
        int[] sum = new int[n];

        // Input names and marks
        for (int i = 0; i < n; i++) {
            System.out.println("Enter student name:");
            name[i] = sc.nextLine();

            System.out.println("Enter marks:");
            for (int j = 0; j < m; j++)
                sum[i] += sc.nextInt();

            sc.nextLine(); // clear buffer
        }

        // Assume 0th student is topper
        int topper = 0;
        int second = -1;

        for (int i = 1; i < n; i++) {
            if (sum[i] > sum[topper]) {p
                second = topper;
                topper = i;
            } else if (second == -1 || sum[i] > sum[second]) {
                second = i;
            }
        }

        System.out.println("Second topper:");
        System.out.println(name[second] + " with marks " + sum[second]);

        sc.close();
    }
}
