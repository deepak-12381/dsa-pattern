 class Node{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
 }
 
 public class LinkedList{
    public static void main(String[] args) {
         

        Node obj=new Node(2);
        System.out.println(obj.data);
        
    }
 }