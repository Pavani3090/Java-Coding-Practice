import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        
        int count = 0;

        // Step 1: Count digits
        int temp = n;
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        // Step 2: Calculate Armstrong sum
        int sum = 0;
        temp = n;

        while (temp != 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, count);
            temp /= 10;
        }

        // Step 3: Check result
        if (sum == n)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not an Armstrong Number");
    }
}