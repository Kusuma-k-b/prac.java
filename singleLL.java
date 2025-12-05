public class SingleLL{
    public static void main(String[] args){
        Node head;
        class Node{
            int data;
            Node next;
            Node(int data){
                this.data=data;
                this.next=null;
             
            }
        }
        SingleLL(){
            head=null;
        }
        void insertAtBeggining(int data){
            Node newnode=new Noded(data);
            if(head==null){
                head=newnode;

            }else{
            newnode.next=head;
            head=newnode;
            }
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data+"-->"temp.next+"-->");
                temp=temp.next;
            }   
        }
        void insertAtBeggining


        void deleteAtBeginning(){
            if(head==null){
                System.out.println("List is Empty");
            }
            head=head.next;
        }
    }
}

