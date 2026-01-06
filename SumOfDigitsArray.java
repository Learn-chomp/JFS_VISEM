import java.util.*;
class SumOfDigitsArray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int output = new int[n]; //memory allocation is completed for both input and output
        System.out.println("Enter N numbers: ");

        for(int i = 0; i < n; i++){
            input[i] = sc.nextInt();
            int sum = 0; 
            int d = 0; 
            int t = input[i];
            while(t > 0){
                d = t % 10;
                output[i] = output[i] + d;
                t= t / 10;
            }
        }
        System.out.println("Sum of Digits: ");
        for(int j = 0; j < n; j++){
            System.out.println("Sum of" + input[j] + "=" + output[j]);

        }
    }
    
}
