public class FirstAndLastOccurence {
    public static void main(String args[]){
        String str = "Programming";
        char key ='g';
        int first =-1 , last = -1;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==key){
                if(first ==-1){
                    first = i;
                }
                last =i;
            }
        }
        System.out.println("First occurence is "+ first + "  Last Occurence is "+ last);

    }
}
