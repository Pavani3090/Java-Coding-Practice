import java.util.*;
public class StringsInbuiltFunctions {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // length of the string 
        //String str = sc.nextLine();
        //System.out.println("length of the string : "+ str.length());

        //accessing the character

        // String str = "Java";

        // System.out.println("character at 0th index : "+ str.charAt(0));

    //     String str = "Programming";
    //     System.out.println("The substring is : "+str.substring(4));
    //     System.out.println("The substring of 0-4 is  :"+str.substring(0,4));
    // 
        // finding particular character or word starting indexl
        // String str = "Banana";
        // System.out.println("The index of a is "+str.indexOf('a'));
        // System.out.println(" the index of nan is : "+ str.indexOf("nan"));
        // System.out.println("the last index of character a is " + str.lastIndexOf('a'));

        //finding words , character

        
        // System.out.println("Do we have python here ? "+ str.contains("Python"));
       

       //startswith and end with

    //    System.out.println("If the string is starting with Java ? "+ str.startsWith("Java"));
    //    System.out.println("If the string is ending with gramming ? "+ str.endsWith("gramming"));

    // toUpperCase() , toLowerCase()
    // String str = "Java Programming";
    // System.out.println("The uppercase word is "+ str.toUpperCase());
    // System.out.println(" the lowercase of word is + "+ str.toLowerCase());

    // String str = "banana";
    // System.out.println("The string after replacing is "+ str.replace('a','o'));


    // converting into character array

    String str = " Java";
     char[] arr = str.toCharArray();
     for(char ch : arr){
        System.out.println(ch);
     }
     StringBuilder obj = new StringBuilder("Pavani");
     System.out.println(obj);
     StringBuffer name = new StringBuffer("Teaches");
     System.out.println(name);

    }

    
}
