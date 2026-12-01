import java.util.*;
public class Arrays{
    public static void main(String args[]){
        //Array: collection of elements of same data type storing in contigious location
        Scanner sc = new Scanner(System.in);
        int[] marks= new int[5];
        marks = new int[]{1,2,3,4,5};
        // System.out.println("1st element " + marks[0]);
        int[] arr= new int[5];
        System.out.print("Enter the arrray elements");
        for(int i=0;i<5;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Elements in arrays are : ");
        for(int i=0;i<5;i++){
            System.out.print(arr[i] + " ");
        }

        



    }
    
}