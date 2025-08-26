public class Node {
    int data;
    Node nextNode;
    public Node(int data,Node next){
        this.data=data;
        this.nextNode=next;
    }
    public void setNextNode(Node next){
        this.nextNode=next;
    }
}
