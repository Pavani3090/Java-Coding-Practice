import java.util.*;
public class sumOfArray{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        //n = 5  , 1 5 8 3 6 sum
        System.out.println("Enter the value of n ");
        int n = sc.nextInt();
        System.out.println("Enter the array elements");
        int[] arr= new int[n];
        int sum =0;
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
            sum +=arr[i];//1+5 +8+3+6
        }
        System.out.println("the sum of array elements is "+ sum);
        n=5 1 2 3 4 5
        sum = n*(n+1)/2;
    }
}