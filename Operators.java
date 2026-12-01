import java.util.*;
//operator in java
public class Operators {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values");
       
        //Arithmetic operators;
        //+,-,*,/,%
        // System.out.println(a+b);
        // System.out.println(a-b);
        // System.out.println(a*b);
        // System.out.println(a/b);
        // System.out.println(a%b);
        
        
        // if(a>b){
        //     System.out.println("true");
        // }else{
        //     System.out.println("false");
        // }
        //Relational Operators;
        //== ,<,>,<= ,>= ,!=
         int a = sc.nextInt();
        // int b= sc.nextInt();

        //logical operators;
        // || or , && and  , ! not;

         //bitwise operators;
        //& ,| ,~ , << ,>>;
       // a= 80  , A , B, C , D , fail
       if(a>90){
        System.out.println("a received A grade");
       }else if(a>80){
        System.out.println("a received B grade");

       }else if(a>70){
        System.out.println("a received C grade");

       }else if(a>60){
        System.out.println("a received D grade");
           }else{
            System.out.println("a is failed");
           }
        

    }
    
}
