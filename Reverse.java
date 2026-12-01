import java.util.*;
public class Reverse{
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        int p1 , p2;
        for(int i=0;i<5/2;i++){
            p1 = i;
            p2 = 5-1-i;
            int temp = arr[p2];
            arr[p2] = arr[p1];
            arr[p1] = temp;
        }
        for(int i : arr){
            System.out.print(i+" ");
        }
    }
}