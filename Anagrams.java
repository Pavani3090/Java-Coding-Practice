public class Anagrams {
    public static void main(String args[]){
        String str1 = "anagram";
        int[] freq = new int[26];

        for(char ch : str1.toCharArray()){
            freq[ch-'a']++;
        }

        for(char ch : str1.toCharArray()){
            if(freq[ch-'a']==1){
                System.out.println("The first non repeating character "+ ch);
                break;
            }
        }

        for(char ch : str1.toCharArray()){
            if(freq[ch-'a']>1){
                System.out.println("The first  repeating character "+ ch);
                break;
            }
        }
        
         
    }
    
}
