public class Frequency {
    public static void main(String args[]){
        String str = "banana";
        int[] freq = new int[26];

        for(char ch : str.toCharArray()){
            freq[ch -'a']++; //a-a =0 , b -- b-a =1
        }

        for(int i=0;i<26 ;i++){
            if(freq[i]>0){
                System.out.println((char)(i +'a') + "  " +i);
            }
            
        }

    }
}
