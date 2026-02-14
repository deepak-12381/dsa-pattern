public class Main3 {
        public class Node {
            int data;
            Node next;
            Node(int val){
                data=val;
                next=null;
            }          
        }
         public class LinkedList{
            Node head;
        LinkedList(){
            head=null;
        }
        public void insertAtBeginning(int val){
            Node newNode= new Node(val);
            if(head==null){
                head=newNode;
            }
            else{
                newNode.next=head;
                head=newNode;
            }          
        }
        public void display(){
            Node temp=head;
            if(temp==null){     
                System.out.println("list is empty");
            }
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp=temp.next;
            }
        }
}
    public static void main(String[] args) {
        Main3 n=new Main3();
        LinkedList list=n.new LinkedList();
        list.insertAtBeginning(5);
        list.insertAtBeginning(8);
        list.display();      
    } 
}

