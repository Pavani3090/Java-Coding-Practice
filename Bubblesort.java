import java.util.Arrays;
public class Bubblesort{
    public static void main(String args[]){
        int arr[] = {2 ,5 , 1 , 7, 4};

        for(int i=0;i<5;i++){
            for(int j=0;j<5-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}