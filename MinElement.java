import java.util.*;
public class MinElement{
    public static void main(String args[]){
         //min element
         //  4 6 2 5 8 3
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the value of n ");
         int n = sc.nextInt();
         System.out.println("Enter the values of arr ");
         int[] arr = new int[n];
         for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
         }
         //logic part
         int minEle =arr[0];
         int maxEle = arr[0];
         for(int i=1;i<n;i++){//  4 6 2 5 8 3
            if(minEle>arr[i]){
                minEle = arr[i];//2 
            }
            if(maxEle<arr[i]){
                maxEle = arr[i];
            }
         }
         System.out.println("Minimum element is "+ minEle);
         System.out.println("Maximim element is "+maxEle);

    }
}