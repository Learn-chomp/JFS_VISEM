import java.util.Scanner;

public class TopStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt(); //reads the integer value(Memory allocation is done)

        int[][] m = new int[n][3]; //2d array(values will be stored in tabular form)

        for (int i = 0; i < n; i++)
            for (int j = 0; j < 3; j++)
                m[i][j] = sc.nextInt();

        int max = -1, student = 0;

        for (int i = 0; i < n; i++) { //('< = less than')
            int sum = 0;
            for (int j = 0; j < 3; j++)
                sum += m[i][j];

            if (sum > max) { //('> = greater than')
                max = sum;
                student = i;
            }
        }

        System.out.println("Student " + (student + 1) + " scored highest: " + max);
        //(student + 1)-"Take the student's number and add 1"(computers often count from 0, so student 0 is actually the first student)
        sc.close();
    }
}
