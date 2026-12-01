public class Bitmanu {
    public static void main(String args[]){
       int count =0;
       int n = 9;//      1001 = 9;
       while(n>0){
        if((n&1)==1){
            count++;
        }
        n = n>>1;
       }
       System.out.println(" the number of set bits are "+ count);
    }
    
}
