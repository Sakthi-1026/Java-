public class CicularLinkedList {
    public static void main(String[] args) {
        CircularNode d = new CircularNode(10,null,null);
        CircularNode d1 = new CircularNode(20,null,null);
        CircularNode d2 = new CircularNode(30,null,null);
        d.setNextnode(d1);
        d1.setPreviousnode(d);
        d1.setNextnode(d2);
        d2.setPreviousnode(d1);
        d2.setNextnode(d);
        d.setPreviousnode(d2);
        System.out.println(d);
        CircularNode startnode = d;

        while(startnode.next != d){
            System.out.println(startnode.data);
            startnode = startnode.next;
        }
    }
}

