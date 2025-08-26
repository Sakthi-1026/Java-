public class DoubleNode {
    int data;
    DoubleNode previous;
    DoubleNode next;
    public DoubleNode(int data,DoubleNode previous,DoubleNode next){
        this.data = data;
        this.previous = previous;
        this.next= next;
    }
    public void setNextnode(DoubleNode next){
        this.next = next;
    }
    public void setPreviousnode(DoubleNode previous){
        this.previous = previous;
    }
}
