import java.util.*;
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        this.left= null;
        this.right = null;
    }
}
public class Binary_tree {
    Node root;
    public void insert(int data){
        Node newNode = new Node(data);
        if(root==null){
            root = newNode;
            return ;
        }
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        
        while(!q.isEmpty()){
            Node temp = q.poll();
            if(temp.left==null){
                temp.left = newNode;
                return;

            }else{
                q.add(temp.left);
            }
           
                if(temp.right==null){
                    temp.right = newNode;
                    return ;
                }else{
                    q.add(temp.right);
                }
            
        }

    }
    public void Level_order(){
            if(root==null){
                return ;
            }
            Queue <Node> q= new LinkedList<>();
            q.add(root);
            while(!q.isEmpty()){
                Node temp =q.poll();
                System.out.print(temp.data +" ");
                if(temp.left!=null){
                    q.add(temp.left);
                }
                if(temp.right!=null){
                    q.add(temp.right);
                }
            }
    }
    //now we will learn the inorder , preorder , postorder traversal
    public void InOrder(Node root){
        if(root==null){
            return;
        }
        InOrder(root.left);
        System.out.print(root.data+" ");
        InOrder(root.right);
    }
    public void PreOrder(Node root){
        if(root==null){
            return ;
        }
        System.out.print(root.data+ " ");
        PreOrder(root.left);
        PreOrder(root.right);
    }
    public void PostOrder(Node root){
        if(root==null){
            return ;
        }
        PostOrder(root.left);
        PostOrder(root.right);
        System.out.print(root.data + " ");
    }

    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Binary_tree tree = new Binary_tree();
        System.out.println("Enter the number of elements to be inserted");
        int n= sc.nextInt();
        for(int i=0;i<n;i++){
            int data = sc.nextInt();
            tree.insert(data);
        }
        System.out.print("level order ");
        tree.Level_order();
        System.out.println();
        System.out.print("In-order traversal ");
        tree.InOrder(tree.root);
        System.out.println();
        System.out.print("Pre-order traversal ");
        tree.PreOrder(tree.root);
        System.out.println();
        System.out.print("Post-order traversal ");
        tree.PostOrder(tree.root);
        System.out.println();


    }
}
