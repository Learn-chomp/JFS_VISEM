import java.util.ArrayList;
import java.util.Scanner;
public class AverageSalary{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        ArrayList<Double> salaries = new ArrayList<>();

        System.out.println("Enter the number of Employees: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.println("Enter the salary of Employee: ");
            salaries.add(sc.nextDouble());
        }

        double sum = 0;
        for(double salary : salaries){
            sum += salary;
        }

        double average = sum / n;

        System.out.println("Average Salary = " + average);


    }
}