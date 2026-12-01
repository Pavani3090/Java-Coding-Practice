class Node{
    int data;
    Node next;
    Node(int data){
        this.data= data;
        this.next=null;
    }
}
public class linkedlist2 {
    static Node  ConvertToLinkedlist(int arr[]){
        Node head= new Node(arr[0]);
        Node temp = head;
        for(int i=1;i<arr.length;i++){
            temp.next= new Node(arr[i]);
            temp = temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int a[]={10,20,30,40,50};
        Node head =ConvertToLinkedlist(a);
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
}
