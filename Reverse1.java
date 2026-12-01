public class Reverse1 {
    public static void main(String args[]){
        String str = "Pavani";
         char[] arr = str.toCharArray();
         int left = 0 , right = str.length() - 1;
         boolean flag = true;
         while(left < right){
            if(arr[left]!=arr[right]){
                flag = false;
                System.out.println("Not palindrome");
                break;
            }
            left++;
            right--;

         }
         if(flag==true){
            System.out.println("Palindrome");
         }
         

        
    }
}
