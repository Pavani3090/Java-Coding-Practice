import java.util.*;
public class Second {
   public static void main(String args[]){
        int arr[] ={ 3 , 4 ,7 ,1 ,5}; //1, 3, 4, 5, 7
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i=0;i<5;i++){
            if(arr[i]>largest){
                second = largest;
                largest = arr[i];
            }
            else if(arr[i]>second && arr[i]!=largest){
                second = arr[i];
            }
        }
        System.out.println("Second largest element "+ second);
   } 
}
