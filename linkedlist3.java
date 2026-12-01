import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next= null;
    }

}
public class linkedlist3 {
    public static Node InsertBegin(int data,Node head){
        Node newNode = new Node(data);
        if(head==null){
            head=newNode;
        }else{
            newNode.next=head;
            head=newNode;
        }
        return head;
    }
    public static Node InsertEnd(int data , Node head){
        Node newnode = new Node(data);
        if(head == null){
            head=newnode;
        }else{
            Node temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            temp.next= newnode;

        }
        return head;
    }
    public static Node DeleteBegin( Node head){
        if(head==null){

            return null;
        }
        head = head.next;
        return head;
    }
    public static Node DeleteEnd(Node head){
        if(head==null){
            System.out.println("List is empty");
            return null;
        }
        Node temp = head;
        Node pre = head;
        while(temp.next!=null){
            pre = temp;
            temp = temp.next;
        }
        pre.next= null;
        return head;
        
    }
       public static Node insertAtPosition(Node head, int data, int pos) {

        Node newNode = new Node(data);

        // Case 1: Insert at beginning
        if (pos == 1) {
            newNode.next = head;
            return newNode;
        }

        Node temp = head;
        int count = 1;

        // Move to (pos-1)th node
        while (temp != null && count < pos - 1) {
            temp = temp.next;
            count++;
        }

        // If position is invalid
        if (temp == null) {
            System.out.println("Position out of range");
            return head;
        }

        // Insert node
        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    public static Node deleteAtPosition(int pos , Node head){
        if(head==null){
            return null;
        }else{
            Node temp = head,pre=head;
            int count=0;
            while(temp.next!=null && count<pos-1){
                pre = temp;
                temp= temp.next;
                count++;
            }
            pre.next =temp.next;
        }
        return head;
    }
    
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of elements");
    int n=sc.nextInt();
    Node head = null;
    // for(int i=0;i<n;i++){
    //     int data = sc.nextInt();
    //     head =InsertBegin(data,head);
    // }
    for(int i=0;i<n;i++){
        int data = sc.nextInt();
        head =InsertEnd(data,head);
    }
    head = deleteAtPosition(2 , head);
    Node temp = head;
    while(temp!=null){
        System.out.print(temp.data + " ");
        temp=temp.next;
    }
 }

}
