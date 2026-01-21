public class Stack {
    private Node top;
    private int height=0;
    class Node{
        int value;
        Node next;
        public Node(int value){
            this.value = value;
        }
    }
    public Stack(int value){
        Node newNode = new Node(value);
        top = newNode;
        height++;
    }
    public void push(int value){
        Node newNode = new Node(value);
        if(top==null){
            top=newNode;
        }
    }
}
