import java.util.*;
public class ArraysEp4 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        //printing all the elements

        int arr[] = {3, 5,  6,8, 9};

        // System.out.println("Array elements are: ");

        // for(int i=0;i<5 ; i++){
        //     System.out.print(arr[i]+" ");
        // }

        // int sum =0;

        // for(int i : arr){
        //     sum += i;
        // }

        // System.out.println("The sum is "+ sum); 
        // Maximum element 

        // int maxi = arr[0];

        // for(int i=1 ; i<5 ;i++){
        //     if(arr[i]>maxi){
        //         maxi = arr[i];
        //     }
        // }
        // System.out.println("the maximum element  is :"+ maxi);

        //minimum element
         

        // int mini = arr[0];

        // for(int i=0;i<5;i++){
        //     if(arr[i]<mini){
        //         mini = arr[i];
        //     }
        // }
        // System.out.println("the minimum value is "+ mini);

        //linear search

        // int key = 15;
        // boolean flag = false;

        // for(int i : arr){
        //     if(i == key){
        //         System.out.println("The element is found");
        //         flag =true;
        //     }
        // }
        // if(flag==false){
        //     System.out.println("the element is not found");
        // }
        // Counting even and odd elements

        int even =0;
        int odd = 0;

        for(int i=0;i<5;i++){
            if(arr[i]%2==0){
                even++;
            }else{
                odd++;
            }
        }
        System.out.println("the even ele count is "+ even +"  The odd ele count is"+ odd);

    }
    
}
