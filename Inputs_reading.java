import java.util.Scanner;

class FirstClass {
    public static void main(String[] args) {
        // System.out.println("Hello, World!");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String  name = sc.next();
        double decimal = sc.nextDouble();
        long bigNum = sc.nextLong();
        char character = sc.next().charAt(0);
        String lineString = sc.nextLine();
        float floatNum = sc.nextFloat();
        System.out.println("Integer: " + num);
        System.out.println("String: " + name);
        System.out.println("Double: " + decimal);
        System.out.println("Long: " + bigNum);
        System.out.println("Character: " + character);
        System.out.println("Line String: " + lineString);
        System.out.println("Float: " + floatNum);
        sc.close();

        
    }
}