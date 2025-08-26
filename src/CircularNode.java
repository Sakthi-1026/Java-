public class CircularNode {
    int data;
    CircularNode previous;
    CircularNode next;
    public CircularNode(int data,CircularNode previous,CircularNode next){
        this.data = data;
        this.previous = previous;
        this.next= next;
    }
    public void setNextnode(CircularNode next){
        this.next = next;
    }
    public void setPreviousnode(CircularNode previous){
        this.previous = previous;
    }
}
