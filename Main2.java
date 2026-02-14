class Node{
    int data;
    Node next;
    Node (int data){
        this.data=data;
        this.next=null;

    }




public class Main2 {
     static Node head;
   static  void addlast(int data)
    {
        Node nn=new Node(data);
        if(head==null)
        {
            head=nn;
            return;
        }
        Node temp=head;
        while(temp.next!=null)
        {
                temp=temp.next;
        }
        temp.next=nn;
    }
    static void display()
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp=temp.next;
        }

        System.out.println();
    }
    public static void main(String[] args) {
     addlast(10);
     display();
    }
    
}


}
