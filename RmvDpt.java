import java.util.*;
public class RmvDpt {
    public static void main(String args[]){
        String str = "Programming";
        HashSet<Character>hs = new HashSet<>();
        for(char ch : str.toCharArray()){
            hs.add(ch);
        }

        for(char ch : hs){
            System.out.print(ch+" ");
        }

    }
}
