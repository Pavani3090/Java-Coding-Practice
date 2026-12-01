public class ReverseWords {
    public static void main(String args[]){
        String str = "Hello Pavani welcome to youtube";

        String[] words = str.split(" ");
        int n = words.length;

        for(int i = n-1 ; i>=0 ;i--){
            System.out.print(words[i]+ " ");
        }
    }
}
