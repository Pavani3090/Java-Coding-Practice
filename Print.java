public class Print{
    static String reverse(String s){
        if(s.length() <=1){
             return s;
        }
        return reverse(s.substring(1) )+ s.charAt(0);
    }
    static void fun(int i ,int n){
        
        if(i==n){
            return ;
        }
        

        System.out.println(i);
         fun(i+1, n);
    }
    static void fun2(int n){
        if(n<1){
            return ;
        }
        fun2(n-1);
        System.out.println(n);
    }
    public static void main(String args[]){
        //fun(1,5);
       // System.out.println(reverse("Hello"));
       fun2(5);

    }
}