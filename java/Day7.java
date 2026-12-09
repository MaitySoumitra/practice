

class CheckNode{
    int data;
    CheckNode next;

    CheckNode(int data){
        this.data=data;
        this.next=null;
    }
}

public class Day7 {
    public static void main(String[] args) {
        CheckNode first=new CheckNode(10);
        CheckNode second=new CheckNode(20);
        CheckNode third=new CheckNode(30);
        first.next=second;
        second.next=third;

        CheckNode temp=first;
        while(temp !=null){
            System.out.println(temp.data);
            temp=temp.next;
        }

    }
    
}
