import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count=0;
        if(num==1){
            System.out.println("Not prime");
        }
        else{
            for(int i=2;i*i<=num;i++){
                if(num%i==0){
                    count++;
                    break;
                }
            }
            if(count==0){
                System.out.println("Prime");
            }
            else{
                System.out.println("Not prime");
            }
        }
    }
}
