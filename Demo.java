import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float a = 25.1234f;
        System.out.printf("%.2f%n",a);
        // System.out.print("Enter a number: ");
        // int number = scanner.nextInt();
        // System.out.println("Hello, World!");
        // System.out.println("You entered: " + number);
        int n = (int)a;
        System.out.println(n);
        float b = (float) n;
        System.out.println(b);
        scanner.close();
        
    }

}
