

public class BS {
    private Node root;
    class Node{
        int value;
        Node left;
        Node right;
        public Node(int value){
            this.value = value;
        }
    }
    public boolean insert(int value){
        Node newNode = new Node(value);
        if(root==null) {
            root = newNode;
        }
        Node temp = root;
        while(true){
            if(temp.value==newNode.value) return false;
            else if(temp.value<newNode.value){
                if(temp.right==null){
                    temp.right = newNode;
                    return true;
                }
                temp = temp.right;
            } else{
                if(temp.left==null){
                    temp.left = newNode;
                    return true;
                }
                temp = temp.left;
            }
        }
    }
    public boolean contains(int value){
        if(root==null) return false;
        Node temp = root;
        while(true){
            if(temp.value==value) return true;
            else if(temp.value<value){
                if(temp.right==null) return false;
                temp = temp.right;
            } else{
                if(temp.left==null) return false;
                temp = temp.left;
            }
        }
    }
}
