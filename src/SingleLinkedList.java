public class SingleLinkedList {
    public static void main(String[] args) {
        Node n1=new Node(5,null);
        System.out.println(n1);
        Node n2=new Node(10,null);
        System.out.println(n2);
        n1.setNextNode(n2);
        Node startnode = n1;
        while(startnode !=null){
            System.out.println(startnode.data);
            System.out.println(startnode.nextNode);
            startnode=startnode.nextNode;
        }
    }
}
