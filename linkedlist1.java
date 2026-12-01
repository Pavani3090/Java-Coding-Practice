class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class linkedlist1{
    public static void main(String[] args){
        Node x= new Node(10);
        System.out.println(x);
        System.out.println(x.data);
    }
}
