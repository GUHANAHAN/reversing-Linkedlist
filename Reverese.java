import java.util.*;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

class Reverese{

    Node head=null;
    void InsertEnd(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
    }
    void reverse(){
        Node prev=null;
        Node curr=head;
        Node next=null;

        
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            
        }
        head=prev;
    }
    
    void swap(int x,int y){
            if(x==y){
                return;
            }
            Node curr=head;
            Node n1=null;
            Node n2=null;

            while(curr!=null){
                if(curr.data==x) n1=curr;       
                if(curr.data==y) n2=curr;
                curr=curr.next;
            }

            if(n1!=null && n2!=null){
            int temp=n1.data;
            n1.data=n2.data;
            n2.data= temp;
            }
        }
        void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;            
                    }
System.out.print("null\n");

        }
        

    public static void main(String[] agrs){
        Reverese list=new Reverese();
        list.InsertEnd(10);
        list.InsertEnd(20);
        list.InsertEnd(30);
        list.InsertEnd(40);
        list.display();
        list.reverse();
        list.display();
        list.swap(10,40);
        list.display();
       
        



    }
}