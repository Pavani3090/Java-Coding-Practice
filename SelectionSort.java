import java.util.Arrays;
public class SelectionSort{
    public static void main(String args[]){
        int arr[] = {4,2,8,3,5};

        for(int i=0;i<5;i++){
            int idx = i;
            for(int j=i;j<5;j++){
                if(arr[j]<arr[idx]){
                    idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[idx];
            arr[idx] = temp;
            

        }
        System.out.println(Arrays.toString(arr));

    }
}