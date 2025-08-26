public class DoubleLinkedList {
    public static void main(String[] args) {
        DoubleNode d = new DoubleNode(10,null,null);
        DoubleNode d1 = new DoubleNode(20,d,null);
        d.setNextnode(d1);
        d1.setPreviousnode(d);
        System.out.println(d);
        DoubleNode startnode =d1;

        while(startnode !=null){
            System.out.println(startnode.data);
            System.out.println(startnode.next);
            System.out.println(startnode.previous.data);
            startnode = startnode.next;


        }
    }
}
